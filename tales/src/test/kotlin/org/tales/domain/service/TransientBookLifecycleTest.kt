package org.tales.domain.service

import com.ninjasquad.springmockk.SpykBean
import io.mockk.every
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.tales.domain.model.BookMetadataPatch
import org.tales.domain.model.Media
import org.tales.domain.model.PathContainedInPath
import org.tales.domain.model.SeriesMetadataPatch
import org.tales.domain.model.TransientBook
import org.tales.domain.model.makeBook
import org.tales.domain.model.makeLibrary
import org.tales.domain.model.makeSeries
import org.tales.domain.persistence.LibraryRepository
import org.tales.domain.persistence.SeriesRepository
import org.tales.infrastructure.metadata.comicrack.ComicInfoProvider
import org.tales.shelfview.domain.persistence.ShelfViewLibraryAccessRepository
import java.nio.file.Files
import java.nio.file.Path

@SpringBootTest
class TransientBookLifecycleTest(
  @Autowired private val seriesLifecycle: SeriesLifecycle,
  @Autowired private val seriesRepository: SeriesRepository,
  @Autowired private val libraryRepository: LibraryRepository,
  @Autowired private val transientBookLifecycle: TransientBookLifecycle,
  @Autowired private val accessRepository: ShelfViewLibraryAccessRepository,
) {
  private val library = makeLibrary()

  @SpykBean
  private lateinit var mockProvider: ComicInfoProvider

  @BeforeAll
  fun `setup library`() {
    libraryRepository.insert(library)
  }

  @AfterAll
  fun teardown() {
    libraryRepository.deleteAll()
  }

  @AfterEach
  fun cleanup() {
    seriesLifecycle.deleteMany(seriesRepository.findAll())
  }

  @Test
  fun `given a PIN-locked library when scanning a folder that contains it then the scan is refused`(
    @TempDir dir: Path,
  ) {
    val media = dir.resolve("media")
    val locked = makeLibrary(name = "locked", url = Files.createDirectories(media.resolve("locked")).toUri().toURL())
    libraryRepository.insert(locked)
    accessRepository.savePinHash(locked.id, "hash")
    try {
      assertThatThrownBy { transientBookLifecycle.scanAndPersist(media.toString()) }
        .isInstanceOf(PathContainedInPath::class.java)
      // the same folder spelled with a detour
      assertThatThrownBy { transientBookLifecycle.scanAndPersist(media.resolve("other").resolve("..").toString()) }
        .isInstanceOf(PathContainedInPath::class.java)

      // without a PIN the folder above a library can be scanned, as before
      accessRepository.deletePin(locked.id)
      assertThat(transientBookLifecycle.scanAndPersist(media.toString())).isEmpty()
    } finally {
      accessRepository.deletePin(locked.id)
      libraryRepository.delete(locked.id)
    }
  }

  @Test
  fun `when getting metadata for transient book then the most specific series name is matched first`() {
    seriesLifecycle.createSeries(makeSeries("Batman and Robin", libraryId = library.id))
    val seriesExact = makeSeries("Batman", libraryId = library.id)
    seriesLifecycle.createSeries(seriesExact)
    seriesLifecycle.createSeries(makeSeries("Batman and Robin (2022)", libraryId = library.id))

    val book =
      TransientBook(
        makeBook("whatever"),
        Media(),
      )

    every { mockProvider.getBookMetadataFromBook(any()) } returns BookMetadataPatch(null, null, null, 15F, null, null, null, null, null, null, emptyList())
    every { mockProvider.getSeriesMetadataFromBook(any(), any()) } returns SeriesMetadataPatch("BATMAN", null, null, null, null, null, null, null, null, null, emptySet())

    val (seriesId, number) = transientBookLifecycle.getMetadata(book)

    assertThat(seriesId).isEqualTo(seriesExact.id)
    assertThat(number).isEqualTo(15F)
  }

  @Test
  fun `when getting metadata for transient book without series then no series is matched`() {
    seriesLifecycle.createSeries(makeSeries("Batman and Robin", libraryId = library.id))
    val seriesExact = makeSeries("Batman", libraryId = library.id)
    seriesLifecycle.createSeries(seriesExact)
    seriesLifecycle.createSeries(makeSeries("Batman and Robin (2022)", libraryId = library.id))

    val book =
      TransientBook(
        makeBook("whatever"),
        Media(),
      )

    every { mockProvider.getBookMetadataFromBook(any()) } returns BookMetadataPatch(null, null, null, null, null, null, null, null, null, null, emptyList())
    every { mockProvider.getSeriesMetadataFromBook(any(), any()) } returns SeriesMetadataPatch(null, null, null, null, null, null, null, null, null, null, emptySet())

    val (seriesId, number) = transientBookLifecycle.getMetadata(book)

    assertThat(seriesId).isNull()
    assertThat(number).isNull()
  }

  @Test
  fun `when getting metadata for transient book with blank series then no series is matched`() {
    seriesLifecycle.createSeries(makeSeries("Batman and Robin", libraryId = library.id))
    val seriesExact = makeSeries("Batman", libraryId = library.id)
    seriesLifecycle.createSeries(seriesExact)
    seriesLifecycle.createSeries(makeSeries("Batman and Robin (2022)", libraryId = library.id))

    val book =
      TransientBook(
        makeBook("whatever"),
        Media(),
      )

    every { mockProvider.getBookMetadataFromBook(any()) } returns BookMetadataPatch(null, null, null, null, null, null, null, null, null, null, emptyList())
    every { mockProvider.getSeriesMetadataFromBook(any(), any()) } returns SeriesMetadataPatch(" ", null, null, null, null, null, null, null, null, null, emptySet())

    val (seriesId, number) = transientBookLifecycle.getMetadata(book)

    assertThat(seriesId).isNull()
    assertThat(number).isNull()
  }
}
