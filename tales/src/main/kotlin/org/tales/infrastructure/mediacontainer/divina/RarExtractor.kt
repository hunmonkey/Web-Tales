package org.tales.infrastructure.mediacontainer.divina

import com.github.junrar.Archive
import com.github.junrar.exception.WrongPasswordException
import com.github.junrar.rarfile.FileHeader
import io.github.oshai.kotlinlogging.KotlinLogging
import net.greypanther.natsort.CaseInsensitiveSimpleNaturalComparator
import org.springframework.stereotype.Service
import org.tales.domain.model.EntryNotFoundException
import org.tales.domain.model.MediaContainerEntry
import org.tales.domain.model.MediaType
import org.tales.domain.model.MediaUnsupportedException
import org.tales.infrastructure.image.ImageAnalyzer
import org.tales.infrastructure.mediacontainer.ContentDetector
import org.tales.shelfview.infrastructure.archive.ArchiveLimitExceededException
import org.tales.shelfview.infrastructure.archive.ArchiveReadBudget
import org.tales.shelfview.infrastructure.archive.ShelfViewArchiveProperties
import org.tales.shelfview.infrastructure.archive.ensureArchiveCompressionRatio
import org.tales.shelfview.infrastructure.archive.ensureArchiveEntrySize
import org.tales.shelfview.infrastructure.archive.ensureArchiveImageDimension
import org.tales.shelfview.infrastructure.archive.extractArchiveBytes
import org.tales.shelfview.infrastructure.archive.withMetadataLimitedRar
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.nio.file.Path
import kotlin.math.min

private val logger = KotlinLogging.logger {}

/** How much of an entry over the image ceiling is unpacked to find out what it is. */
private const val DETECTION_PREFIX_BYTES = 64L * 1024

@Service
class RarExtractor(
  private val contentDetector: ContentDetector,
  private val imageAnalyzer: ImageAnalyzer,
  private val archiveProperties: ShelfViewArchiveProperties,
) : DivinaExtractor {
  private val natSortComparator: Comparator<String> = CaseInsensitiveSimpleNaturalComparator.getInstance()

  override fun mediaTypes(): List<String> = listOf(MediaType.RAR_GENERIC.type, MediaType.RAR_4.type, MediaType.RAR_5.type)

  override fun getEntries(
    path: Path,
    analyzeDimensions: Boolean,
  ): List<MediaContainerEntry> =
    withRar(path) { rar ->
      validateArchive(rar)
      val budget = ArchiveReadBudget(archiveProperties)
      val entries = collectHeaders(rar, budget)
      val solid = checkSolidRatio(entries)

      entries
        .map { entry ->
          try {
            if (entry.fullUnpackSize > archiveProperties.maxImageBytes) return@map analyzeOversizedEntry(rar, entry, budget)
            ensureEntryWithinLimits(entry.fullUnpackSize, entry.fullPackSize.takeUnless { solid })
            val buffer = extractEntry(rar, entry, budget)
            val mediaType = buffer.inputStream().use { contentDetector.detectMediaType(it) }
            val dimension =
              if (analyzeDimensions && contentDetector.isImage(mediaType))
                buffer.inputStream().use { imageAnalyzer.getDimension(it) }
              else
                null
            ensureArchiveImageDimension(dimension, archiveProperties)
            val fileSize = entry.fullUnpackSize
            MediaContainerEntry(name = entry.fileName, mediaType = mediaType, dimension = dimension, fileSize = fileSize)
          } catch (e: ArchiveLimitExceededException) {
            throw e
          } catch (e: Exception) {
            logger.warn { "Could not analyze a RAR entry: errorType=${e.javaClass.simpleName}" }
            MediaContainerEntry(name = entry.fileName, comment = e.message)
          }
        }.sortedWith(compareBy(natSortComparator) { it.name })
    }

  override fun getEntryStream(
    path: Path,
    entryName: String,
  ): ByteArray =
    withRar(path) { rar ->
      validateArchive(rar)
      val budget = ArchiveReadBudget(archiveProperties)
      val entries = collectHeaders(rar, budget)
      val solid = checkSolidRatio(entries)
      val header =
        entries.firstOrNull { it.fileName == entryName }
          ?: throw EntryNotFoundException("Archive entry does not exist")
      ensureEntryWithinLimits(header.fullUnpackSize, header.fullPackSize.takeUnless { solid })
      val bytes = extractEntry(rar, header, budget)
      validateImageBytes(bytes)
      bytes
    }

  private fun <T> withRar(
    path: Path,
    block: (Archive) -> T,
  ): T =
    try {
      withMetadataLimitedRar(path, archiveProperties, block)
    } catch (_: WrongPasswordException) {
      throw MediaUnsupportedException("Encrypted RAR archives are not supported", "ERR_1002")
    }

  private fun validateArchive(rar: Archive) {
    if (rar.isEncrypted) throw MediaUnsupportedException("Encrypted RAR archives are not supported", "ERR_1002")
    if (rar.mainHeader?.isMultiVolume == true) throw MediaUnsupportedException("Multi-Volume RAR archives are not supported", "ERR_1004")
  }

  private fun collectHeaders(
    rar: Archive,
    budget: ArchiveReadBudget,
  ): List<FileHeader> {
    val result = mutableListOf<FileHeader>()
    while (true) {
      val entry = rar.nextFileHeader() ?: break
      budget.recordEntry()
      if (entry.isEncrypted) throw MediaUnsupportedException("Encrypted RAR archives are not supported", "ERR_1002")
      if (!entry.isDirectory) result += entry
    }
    return result
  }

  /**
   * The entries of a solid archive share one compressed stream, so the packed size of a single
   * entry says nothing about it: the ratio is checked once over the whole archive instead.
   * Reading one page still unpacks every entry before it (junrar skips them into a null sink).
   */
  private fun checkSolidRatio(entries: List<FileHeader>): Boolean {
    if (entries.none { it.isSolid }) return false
    ensureArchiveCompressionRatio(entries.sumOf { it.fullUnpackSize }, entries.sumOf { it.fullPackSize }, archiveProperties.maxCompressionRatio)
    return true
  }

  private fun extractEntry(
    rar: Archive,
    entry: FileHeader,
    budget: ArchiveReadBudget,
  ): ByteArray =
    try {
      extractArchiveBytes(entry.fullUnpackSize, archiveProperties.maxImageBytes, "SHELFVIEW_ARCHIVE_ENTRY_TOO_LARGE", budget) { output ->
        rar.extractFile(entry, output)
      }
    } catch (e: Exception) {
      generateSequence<Throwable>(e) { it.cause }
        .filterIsInstance<ArchiveLimitExceededException>()
        .firstOrNull()
        ?.let { throw it }
      throw e
    }

  /**
   * Same rule as ZIP (SV-1317): the image ceiling fails the archive only for an image. An entry
   * over the ceiling is told apart by its first bytes, so a video beside the pictures is listed
   * as a file that is not a page instead of rejecting the whole book.
   */
  private fun analyzeOversizedEntry(
    rar: Archive,
    entry: FileHeader,
    budget: ArchiveReadBudget,
  ): MediaContainerEntry {
    val prefix = PrefixOutputStream(min(archiveProperties.maxImageBytes, DETECTION_PREFIX_BYTES).toInt())
    budget.recordBytes(prefix.limit.toLong())
    try {
      rar.extractFile(entry, prefix)
    } catch (e: Exception) {
      // A full prefix means the stream stopped the extraction itself; anything else is a real failure.
      if (prefix.size() < prefix.limit) throw e
    }
    val mediaType = prefix.toByteArray().inputStream().use { contentDetector.detectMediaType(it) }
    if (contentDetector.isImage(mediaType)) ensureEntryWithinLimits(entry.fullUnpackSize, entry.fullPackSize)
    return MediaContainerEntry(name = entry.fileName, mediaType = mediaType, fileSize = entry.fullUnpackSize)
  }

  private fun ensureEntryWithinLimits(
    unpackedSize: Long,
    packedSize: Long?,
  ) {
    ensureArchiveEntrySize(unpackedSize, archiveProperties.maxImageBytes, "SHELFVIEW_ARCHIVE_ENTRY_TOO_LARGE")
    ensureArchiveCompressionRatio(unpackedSize, packedSize, archiveProperties.maxCompressionRatio)
  }

  private fun validateImageBytes(bytes: ByteArray) {
    val mediaType = contentDetector.detectMediaType(bytes.inputStream())
    if (contentDetector.isImage(mediaType)) {
      ensureArchiveImageDimension(imageAnalyzer.getDimension(bytes.inputStream()), archiveProperties)
    }
  }
}

/** Keeps the first [limit] bytes written, then throws to stop whoever is still writing. */
private class PrefixOutputStream(
  val limit: Int,
) : ByteArrayOutputStream() {
  override fun write(value: Int) = write(byteArrayOf(value.toByte()), 0, 1)

  override fun write(
    source: ByteArray,
    offset: Int,
    length: Int,
  ) {
    val taken = min(length, limit - size())
    super.write(source, offset, taken)
    if (taken < length) throw IOException("Prefix read")
  }
}
