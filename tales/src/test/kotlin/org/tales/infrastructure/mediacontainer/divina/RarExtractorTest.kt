package org.tales.infrastructure.mediacontainer.divina

import io.mockk.every
import io.mockk.mockk
import org.apache.tika.config.TikaConfig
import org.assertj.core.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.springframework.core.io.ClassPathResource
import org.tales.captureLogs
import org.tales.domain.model.Dimension
import org.tales.domain.model.MediaUnsupportedException
import org.tales.infrastructure.image.ImageAnalyzer
import org.tales.infrastructure.mediacontainer.ContentDetector
import org.tales.shelfview.infrastructure.archive.ArchiveLimitExceededException
import org.tales.shelfview.infrastructure.archive.ShelfViewArchiveProperties
import java.io.InputStream

class RarExtractorTest {
  private val contentDetector = ContentDetector(TikaConfig())
  private val imageAnalyzer = ImageAnalyzer()
  private val archiveProperties = ShelfViewArchiveProperties()
  private val rarExtractor = RarExtractor(contentDetector, imageAnalyzer, archiveProperties)

  @BeforeEach
  fun resetArchiveLimits() {
    archiveProperties.maxEntries = 10_000
    archiveProperties.maxImageBytes = 50L * 1024 * 1024
  }

  @Test
  fun `given rar file when parsing for entries then returns all images`() {
    val fileResource = ClassPathResource("archives/rar4.rar")

    val entries = rarExtractor.getEntries(fileResource.file.toPath(), true)

    Assertions.assertThat(entries).hasSize(3)
    with(entries.first()) {
      Assertions.assertThat(name).isEqualTo("tales-1.png")
      Assertions.assertThat(mediaType).isEqualTo("image/png")
      Assertions.assertThat(dimension).isEqualTo(Dimension(48, 48))
      Assertions.assertThat(fileSize).isEqualTo(3108)
    }
  }

  @Test
  fun `given rar file when parsing for entries without analyzing dimensions then returns all images without dimensions`() {
    val fileResource = ClassPathResource("archives/rar4.rar")

    val entries = rarExtractor.getEntries(fileResource.file.toPath(), false)

    Assertions.assertThat(entries).hasSize(3)
    with(entries.first()) {
      Assertions.assertThat(name).isEqualTo("tales-1.png")
      Assertions.assertThat(mediaType).isEqualTo("image/png")
      Assertions.assertThat(dimension).isNull()
      Assertions.assertThat(fileSize).isEqualTo(3108)
    }
  }

  @Test
  fun `given rar over entry count limit when parsing for entries then rejects archive`() {
    archiveProperties.maxEntries = 2
    val fileResource = ClassPathResource("archives/rar4.rar")

    Assertions
      .assertThatThrownBy { rarExtractor.getEntries(fileResource.file.toPath(), false) }
      .isInstanceOf(ArchiveLimitExceededException::class.java)
      .hasMessage("SHELFVIEW_ARCHIVE_TOO_MANY_ENTRIES")
  }

  @Test
  fun `given rar entry over image byte limit when parsing for entries then rejects archive`() {
    archiveProperties.maxImageBytes = 3107
    val fileResource = ClassPathResource("archives/rar4.rar")

    Assertions
      .assertThatThrownBy { rarExtractor.getEntries(fileResource.file.toPath(), false) }
      .isInstanceOf(ArchiveLimitExceededException::class.java)
      .hasMessage("SHELFVIEW_ARCHIVE_ENTRY_TOO_LARGE")
  }

  @Test
  fun `given rar with non image entries over image byte limit when parsing for entries then lists them without rejecting archive`() {
    archiveProperties.maxImageBytes = 3107
    val prefixes = mutableListOf<ByteArray>()
    val videoDetector = mockk<ContentDetector>()
    every { videoDetector.detectMediaType(any<InputStream>()) } answers {
      prefixes += firstArg<InputStream>().readAllBytes()
      "video/mp4"
    }
    every { videoDetector.isImage(any()) } returns false
    val extractor = RarExtractor(videoDetector, imageAnalyzer, archiveProperties)

    val entries = extractor.getEntries(ClassPathResource("archives/rar4.rar").file.toPath(), true)

    Assertions.assertThat(entries).hasSize(3)
    Assertions.assertThat(entries).allMatch { it.mediaType == "video/mp4" && it.dimension == null && it.fileSize == 3108L }
    // Each entry is cut off after its first bytes; the next one must still start at its own beginning.
    Assertions.assertThat(prefixes).hasSize(3)
    Assertions.assertThat(prefixes).allMatch { it.size == 3107 && String(it, 1, 3, Charsets.US_ASCII) == "PNG" }
  }

  @Test
  fun `given rar entry over image byte limit when reading page then rejects before allocation`() {
    archiveProperties.maxImageBytes = 3107
    val fileResource = ClassPathResource("archives/rar4.rar")

    Assertions
      .assertThatThrownBy { rarExtractor.getEntryStream(fileResource.file.toPath(), "tales-1.png") }
      .isInstanceOf(ArchiveLimitExceededException::class.java)
      .hasMessage("SHELFVIEW_ARCHIVE_ENTRY_TOO_LARGE")
  }

  @Test
  fun `rar parser failure log omits raw parser message`() {
    val failingDetector = mockk<ContentDetector>()
    every { failingDetector.detectMediaType(any<InputStream>()) } throws IllegalStateException(SENSITIVE_PARSER_MESSAGE)
    val extractor = RarExtractor(failingDetector, imageAnalyzer, archiveProperties)
    val archive = ClassPathResource("archives/rar4.rar").file.toPath()

    val captured = captureLogs(RarExtractor::class.java) { extractor.getEntries(archive, false) }

    Assertions.assertThat(captured.result).hasSize(3)
    Assertions.assertThat(captured.result).allMatch { it.comment == SENSITIVE_PARSER_MESSAGE }
    Assertions.assertThat(captured.rendered).contains("errorType=IllegalStateException")
    Assertions.assertThat(captured.rendered).doesNotContain(SENSITIVE_PARSER_MESSAGE, archive.toString(), "IllegalStateException:")
  }

  // RAR5 and solid archives are read by the same extractor since upstream 1.30.3 (junrar 8).
  @ParameterizedTest
  @ValueSource(strings = ["rar4.rar", "rar4-solid.rar", "rar5.rar", "rar5-solid.rar"])
  fun `given rar archive of any supported kind when reading then every page is listed and readable`(fileName: String) {
    val path = ClassPathResource("archives/$fileName").file.toPath()

    val entries = rarExtractor.getEntries(path, true)

    Assertions.assertThat(entries).hasSize(if (fileName == "rar5.rar") 1 else 3)
    Assertions.assertThat(entries).allMatch { it.mediaType == "image/png" && it.dimension == Dimension(48, 48) && it.comment == null }
    // Pages are asked for one at a time and in any order, which a solid archive must survive.
    entries.reversed().forEach { entry ->
      val bytes = rarExtractor.getEntryStream(path, entry.name)
      Assertions.assertThat(bytes.size.toLong()).isEqualTo(entry.fileSize)
      Assertions.assertThat(String(bytes, 1, 3, Charsets.US_ASCII)).isEqualTo("PNG")
    }
  }

  @ParameterizedTest
  @ValueSource(strings = ["rar4-encrypted.rar", "rar5-encrypted.rar"])
  fun `given encrypted rar archive when parsing for entries then it is reported as unsupported`(fileName: String) {
    val path = ClassPathResource("archives/$fileName").file.toPath()

    Assertions
      .assertThatThrownBy { rarExtractor.getEntries(path, false) }
      .isInstanceOf(MediaUnsupportedException::class.java)
  }

  @Test
  fun `given rar5 over entry count limit when parsing for entries then rejects archive`() {
    archiveProperties.maxEntries = 2

    Assertions
      .assertThatThrownBy { rarExtractor.getEntries(ClassPathResource("archives/rar5-solid.rar").file.toPath(), false) }
      .isInstanceOf(ArchiveLimitExceededException::class.java)
      .hasMessage("SHELFVIEW_ARCHIVE_TOO_MANY_ENTRIES")
  }

  @Test
  fun `given rar5 entry over image byte limit when parsing for entries then rejects archive`() {
    archiveProperties.maxImageBytes = 3107
    val fileResource = ClassPathResource("archives/rar5.rar")

    Assertions
      .assertThatThrownBy { rarExtractor.getEntries(fileResource.file.toPath(), false) }
      .isInstanceOf(ArchiveLimitExceededException::class.java)
      .hasMessage("SHELFVIEW_ARCHIVE_ENTRY_TOO_LARGE")
  }

  @Test
  fun `given rar5 with non image entries over image byte limit when parsing for entries then lists them without rejecting archive`() {
    archiveProperties.maxImageBytes = 3107
    val videoDetector = mockk<ContentDetector>()
    every { videoDetector.detectMediaType(any<InputStream>()) } returns "video/mp4"
    every { videoDetector.isImage(any()) } returns false
    val extractor = RarExtractor(videoDetector, imageAnalyzer, archiveProperties)

    val entries = extractor.getEntries(ClassPathResource("archives/rar5.rar").file.toPath(), false)

    Assertions.assertThat(entries).isNotEmpty
    Assertions.assertThat(entries).allMatch { it.mediaType == "video/mp4" && it.comment == null }
  }

  @Test
  fun `rar5 parser failure log omits raw parser message`() {
    val failingDetector = mockk<ContentDetector>()
    every { failingDetector.detectMediaType(any<InputStream>()) } throws IllegalStateException(SENSITIVE_PARSER_MESSAGE)
    val extractor = RarExtractor(failingDetector, imageAnalyzer, archiveProperties)
    val archive = ClassPathResource("archives/rar5.rar").file.toPath()

    val captured = captureLogs(RarExtractor::class.java) { extractor.getEntries(archive, false) }

    Assertions.assertThat(captured.result).isNotEmpty
    Assertions.assertThat(captured.result).allMatch { it.comment == SENSITIVE_PARSER_MESSAGE }
    Assertions.assertThat(captured.rendered).contains("errorType=IllegalStateException")
    Assertions.assertThat(captured.rendered).doesNotContain(SENSITIVE_PARSER_MESSAGE, archive.toString(), "IllegalStateException:")
  }

  private companion object {
    const val SENSITIVE_PARSER_MESSAGE = "SV1274_PRIVATE_RAR_PARSER_DETAIL"
  }
}
