package org.tales.domain.service

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.tales.domain.model.BookMetadataPatchCapability
import org.tales.domain.model.Media
import org.tales.domain.model.MediaNotReadyException
import org.tales.domain.model.MediaProfile
import org.tales.domain.model.PathContainedInPath
import org.tales.domain.model.SearchCondition
import org.tales.domain.model.SearchContext
import org.tales.domain.model.SearchOperator
import org.tales.domain.model.TransientBook
import org.tales.domain.model.TypedBytes
import org.tales.domain.model.toBookWithMedia
import org.tales.domain.persistence.LibraryRepository
import org.tales.domain.persistence.SeriesRepository
import org.tales.domain.persistence.TransientBookRepository
import org.tales.infrastructure.image.ImageType
import org.tales.infrastructure.metadata.BookMetadataProvider
import org.tales.infrastructure.metadata.SeriesMetadataFromBookProvider
import org.tales.shelfview.domain.persistence.ShelfViewLibraryAccessRepository
import java.nio.file.Paths

@Service
class TransientBookLifecycle(
  private val transientBookRepository: TransientBookRepository,
  private val bookAnalyzer: BookAnalyzer,
  private val fileSystemScanner: FileSystemScanner,
  private val libraryRepository: LibraryRepository,
  private val libraryAccessRepository: ShelfViewLibraryAccessRepository,
  @Qualifier("pdfImageType")
  private val pdfImageType: ImageType,
  private val seriesRepository: SeriesRepository,
  private val seriesMetadataProviders: List<SeriesMetadataFromBookProvider>,
  bookMetadataProviders: List<BookMetadataProvider>,
) {
  val bookMetadataProviders = bookMetadataProviders.filter { it.capabilities.contains(BookMetadataPatchCapability.NUMBER_SORT) }

  fun scanAndPersist(filePath: String): List<TransientBook> {
    // normalized, so that a detour through ".." cannot hide where the folder really is
    val folderToScan = Paths.get(filePath).toAbsolutePath().normalize()

    val lockedLibraryIds = libraryAccessRepository.findLockedLibraryIds()
    libraryRepository.findAll().forEach { library ->
      if (folderToScan.startsWith(library.path)) throw PathContainedInPath("Cannot scan folder that is part of an existing library", "ERR_1017")
      // A folder above a PIN-locked library would list and serve its files without the PIN (ADR-0022).
      if (library.id in lockedLibraryIds && library.path.startsWith(folderToScan)) throw PathContainedInPath("Cannot scan folder that contains a locked library", "ERR_1017")
    }

    val books =
      fileSystemScanner
        .scanRootFolder(folderToScan)
        .series.values
        .flatten()
        .map { TransientBook(it, Media()) }

    transientBookRepository.save(books)

    return books
  }

  fun analyzeAndPersist(transientBook: TransientBook): TransientBook {
    val media = bookAnalyzer.analyze(transientBook.book, true)
    val (seriesId, number) = getMetadata(transientBook.copy(media = media))

    val updated = transientBook.copy(media = media, metadata = TransientBook.Metadata(number, seriesId))
    transientBookRepository.save(updated)

    return updated
  }

  fun getMetadata(transientBook: TransientBook): Pair<String?, Float?> {
    val bookWithMedia = transientBook.toBookWithMedia()
    val number = bookMetadataProviders.firstNotNullOfOrNull { it.getBookMetadataFromBook(bookWithMedia)?.numberSort }
    val seriesNamesFromMetadata =
      seriesMetadataProviders
        .flatMap {
          buildList {
            if (it.supportsAppendVolume) add(it.getSeriesMetadataFromBook(bookWithMedia, true)?.title?.ifBlank { null })
            add(it.getSeriesMetadataFromBook(bookWithMedia, false)?.title?.ifBlank { null })
          }
        }.filterNotNull()

    val series =
      if (seriesNamesFromMetadata.isNotEmpty()) {
        val exactSearch = SearchCondition.AnyOfSeries(seriesNamesFromMetadata.map { SearchCondition.Title(SearchOperator.Is(it)) })
        val exactMatches = seriesRepository.findAll(exactSearch, SearchContext.ofAnonymousUser(), Pageable.unpaged())
        if (!exactMatches.isEmpty) {
          exactMatches.content.first()
        } else {
          val containsSearch = SearchCondition.AnyOfSeries(seriesNamesFromMetadata.map { SearchCondition.Title(SearchOperator.Contains(it)) })
          seriesRepository.findAll(containsSearch, SearchContext.ofAnonymousUser(), Pageable.unpaged()).content.firstOrNull()
        }
      } else {
        null
      }

    return series?.id to number
  }

  @Throws(
    MediaNotReadyException::class,
    IndexOutOfBoundsException::class,
  )
  fun getBookPage(
    transientBook: TransientBook,
    number: Int,
  ): TypedBytes {
    val pageContent = bookAnalyzer.getPageContent(transientBook.toBookWithMedia(), number)
    val pageMediaType =
      if (transientBook.media.profile == MediaProfile.PDF)
        pdfImageType.mediaType
      else
        transientBook.media.pages[number - 1].mediaType

    return TypedBytes(pageContent, pageMediaType)
  }
}
