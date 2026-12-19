package org.tales.interfaces.api.rest

import io.github.oshai.kotlinlogging.KotlinLogging
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.context.ApplicationEventPublisher
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.context.request.ServletWebRequest
import org.springframework.web.context.request.WebRequest
import org.springframework.web.multipart.MultipartFile
import org.springframework.web.server.ResponseStatusException
import org.tales.application.query.UnpagedSorted
import org.tales.application.tasks.HIGHEST_PRIORITY
import org.tales.application.tasks.HIGH_PRIORITY
import org.tales.application.tasks.LOWEST_PRIORITY
import org.tales.application.tasks.TaskEmitter
import org.tales.domain.model.BookSearch
import org.tales.domain.model.Dimension
import org.tales.domain.model.DomainEvent
import org.tales.domain.model.ImageConversionException
import org.tales.domain.model.MarkSelectedPreference
import org.tales.domain.model.Media
import org.tales.domain.model.MediaExtensionEpub
import org.tales.domain.model.MediaNotReadyException
import org.tales.domain.model.MediaProfile
import org.tales.domain.model.ReadStatus
import org.tales.domain.model.SearchCondition
import org.tales.domain.model.SearchContext
import org.tales.domain.model.SearchOperator
import org.tales.domain.model.ThumbnailBook
import org.tales.domain.persistence.BookMetadataRepository
import org.tales.domain.persistence.BookRepository
import org.tales.domain.persistence.MediaRepository
import org.tales.domain.persistence.ReadListRepository
import org.tales.domain.persistence.ThumbnailBookRepository
import org.tales.domain.service.BookAnalyzer
import org.tales.domain.service.BookLifecycle
import org.tales.infrastructure.image.ImageAnalyzer
import org.tales.infrastructure.mediacontainer.ContentDetector
import org.tales.infrastructure.openapi.OpenApiConfiguration
import org.tales.infrastructure.openapi.PageableAsQueryParam
import org.tales.infrastructure.openapi.PageableWithoutSortAsQueryParam
import org.tales.infrastructure.security.TalesPrincipal
import org.tales.infrastructure.web.getMediaTypeOrDefault
import org.tales.interfaces.api.CommonBookController
import org.tales.interfaces.api.ContentRestrictionChecker
import org.tales.interfaces.api.WebPubGenerator
import org.tales.interfaces.api.dto.MEDIATYPE_DIVINA_JSON_VALUE
import org.tales.interfaces.api.dto.MEDIATYPE_POSITION_LIST_JSON
import org.tales.interfaces.api.dto.MEDIATYPE_POSITION_LIST_JSON_VALUE
import org.tales.interfaces.api.dto.MEDIATYPE_WEBPUB_JSON_VALUE
import org.tales.interfaces.api.dto.WPPublicationDto
import org.tales.interfaces.api.getBookLastModified
import org.tales.interfaces.api.persistence.BookDtoRepository
import org.tales.interfaces.api.rest.dto.BookDto
import org.tales.interfaces.api.rest.dto.BookImportBatchDto
import org.tales.interfaces.api.rest.dto.BookMetadataUpdateDto
import org.tales.interfaces.api.rest.dto.PageDto
import org.tales.interfaces.api.rest.dto.R2Positions
import org.tales.interfaces.api.rest.dto.ReadListDto
import org.tales.interfaces.api.rest.dto.ReadProgressUpdateDto
import org.tales.interfaces.api.rest.dto.ThumbnailBookDto
import org.tales.interfaces.api.rest.dto.patch
import org.tales.interfaces.api.rest.dto.restrictUrl
import org.tales.interfaces.api.rest.dto.toDto
import org.tales.interfaces.api.setImageLastModified
import org.tales.interfaces.api.setNotModified
import java.nio.file.NoSuchFileException
import java.time.LocalDate
import java.time.ZoneOffset
import kotlin.io.path.isWritable
import kotlin.io.path.notExists

private val logger = KotlinLogging.logger {}

data class DuplicateBookDeleteRequest(
  val bookIds: Set<String>,
)

@RestController
@RequestMapping(produces = [MediaType.APPLICATION_JSON_VALUE])
class BookController(
  private val taskEmitter: TaskEmitter,
  private val bookAnalyzer: BookAnalyzer,
  private val bookLifecycle: BookLifecycle,
  private val bookRepository: BookRepository,
  private val bookMetadataRepository: BookMetadataRepository,
  private val mediaRepository: MediaRepository,
  private val bookDtoRepository: BookDtoRepository,
  private val readListRepository: ReadListRepository,
  private val contentDetector: ContentDetector,
  private val imageAnalyzer: ImageAnalyzer,
  private val eventPublisher: ApplicationEventPublisher,
  private val thumbnailBookRepository: ThumbnailBookRepository,
  private val webPubGenerator: WebPubGenerator,
  private val contentRestrictionChecker: ContentRestrictionChecker,
  private val commonBookController: CommonBookController,
) {
  @Deprecated("use /v1/books/list instead")
  @PageableAsQueryParam
  @GetMapping("api/v1/books")
  @Operation(summary = "List books", description = "Use POST /api/v1/books/list instead. Deprecated since 1.19.0.", tags = [OpenApiConfiguration.TagNames.BOOKS, OpenApiConfiguration.TagNames.DEPRECATED])
  fun getAllBooksDeprecated(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @RequestParam(name = "search", required = false) searchTerm: String? = null,
    @RequestParam(name = "library_id", required = false) libraryIds: List<String>? = null,
    @RequestParam(name = "media_status", required = false) mediaStatus: List<Media.Status>? = null,
    @RequestParam(name = "read_status", required = false) readStatus: List<ReadStatus>? = null,
    @RequestParam(name = "released_after", required = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    releasedAfter: LocalDate? = null,
    @RequestParam(name = "tag", required = false) tags: List<String>? = null,
    @RequestParam(name = "unpaged", required = false) unpaged: Boolean = false,
    @Parameter(hidden = true) page: Pageable,
  ): Page<BookDto> {
    val sort =
      when {
        page.sort.isSorted -> page.sort
        !searchTerm.isNullOrBlank() -> Sort.by("relevance")
        else -> Sort.unsorted()
      }

    val pageRequest =
      if (unpaged)
        UnpagedSorted(sort)
      else
        PageRequest.of(
          page.pageNumber,
          page.pageSize,
          sort,
        )

    val bookSearch =
      BookSearch(
        SearchCondition.AllOfBook(
          buildList {
            if (!libraryIds.isNullOrEmpty()) add(SearchCondition.AnyOfBook(libraryIds.map { SearchCondition.LibraryId(SearchOperator.Is(it)) }))
            if (!mediaStatus.isNullOrEmpty()) add(SearchCondition.AnyOfBook(mediaStatus.map { SearchCondition.MediaStatus(SearchOperator.Is(it)) }))
            if (!readStatus.isNullOrEmpty()) add(SearchCondition.AnyOfBook(readStatus.map { SearchCondition.ReadStatus(SearchOperator.Is(it)) }))
            if (!tags.isNullOrEmpty()) add(SearchCondition.AnyOfBook(tags.map { SearchCondition.Tag(SearchOperator.Is(it)) }))
            releasedAfter?.let { add(SearchCondition.ReleaseDate(SearchOperator.After(it.atStartOfDay(ZoneOffset.UTC)))) }
          },
        ),
        searchTerm,
      )

    return bookDtoRepository
      .findAll(bookSearch, SearchContext(principal.user), pageRequest)
      .map { it.restrictUrl(!principal.user.isAdmin) }
  }

  @PageableAsQueryParam
  @PostMapping("api/v1/books/list")
  @Operation(summary = "List books", tags = [OpenApiConfiguration.TagNames.BOOKS])
  fun getBooks(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @RequestBody search: BookSearch,
    @RequestParam(name = "unpaged", required = false) unpaged: Boolean = false,
    @Parameter(hidden = true) page: Pageable,
  ): Page<BookDto> {
    val sort =
      when {
        page.sort.isSorted -> page.sort
        !search.fullTextSearch.isNullOrBlank() -> Sort.by("relevance")
        else -> Sort.unsorted()
      }

    val pageRequest =
      if (unpaged)
        UnpagedSorted(sort)
      else
        PageRequest.of(
          page.pageNumber,
          page.pageSize,
          sort,
        )

    return bookDtoRepository
      .findAll(search, SearchContext(principal.user), pageRequest)
      .map { it.restrictUrl(!principal.user.isAdmin) }
  }

  @Operation(summary = "List latest books", description = "Return newly added or updated books.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PageableWithoutSortAsQueryParam
  @GetMapping("api/v1/books/latest")
  fun getBooksLatest(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @RequestParam(name = "unpaged", required = false) unpaged: Boolean = false,
    @Parameter(hidden = true) page: Pageable,
  ): Page<BookDto> {
    val sort = Sort.by(Sort.Order.desc("lastModifiedDate"))

    val pageRequest =
      if (unpaged)
        UnpagedSorted(sort)
      else
        PageRequest.of(
          page.pageNumber,
          page.pageSize,
          sort,
        )

    return bookDtoRepository
      .findAll(
        SearchContext(principal.user),
        pageRequest,
      ).map { it.restrictUrl(!principal.user.isAdmin) }
  }

  @Operation(summary = "List books on deck", description = "Return first unread book of series with at least one book read and no books in progress.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PageableWithoutSortAsQueryParam
  @GetMapping("api/v1/books/ondeck")
  fun getBooksOnDeck(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @RequestParam(name = "library_id", required = false) libraryIds: List<String>? = null,
    @Parameter(hidden = true) page: Pageable,
  ): Page<BookDto> =
    bookDtoRepository
      .findAllOnDeck(
        principal.user.id,
        principal.user.getAuthorizedLibraryIds(libraryIds),
        page,
        principal.user.restrictions,
      ).map { it.restrictUrl(!principal.user.isAdmin) }

  @Operation(summary = "List duplicate books", description = "Return books that have the same file hash.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PageableAsQueryParam
  @GetMapping("api/v1/books/duplicates")
  @PreAuthorize("hasRole('ADMIN')")
  fun getBooksDuplicates(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @RequestParam(name = "unpaged", required = false) unpaged: Boolean = false,
    @Parameter(hidden = true) page: Pageable,
  ): Page<BookDto> {
    val sort =
      when {
        page.sort.isSorted -> page.sort
        else -> Sort.by(Sort.Order.asc("fileHash"))
      }

    val pageRequest =
      if (unpaged)
        Pageable.unpaged()
      else
        PageRequest.of(
          page.pageNumber,
          page.pageSize,
          sort,
        )

    return bookDtoRepository.findAllDuplicates(principal.user.id, pageRequest)
  }

  @Operation(summary = "Remove duplicate books from library", description = "Remove the selected duplicate books from the library. Files on disk are never touched.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PostMapping("api/v1/books/duplicates/delete")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun deleteDuplicateBookFiles(
    @RequestBody request: DuplicateBookDeleteRequest,
  ) {
    if (request.bookIds.isEmpty())
      throw ResponseStatusException(HttpStatus.BAD_REQUEST, "No book IDs provided")

    val books =
      request.bookIds.map { bookId ->
        bookRepository.findByIdOrNull(bookId) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found")
      }

    val duplicateHashes =
      bookRepository
        .findAll()
        .asSequence()
        .filter { it.deletedDate == null && it.fileHash.isNotBlank() }
        .groupBy { it.fileHash }
        .filterValues { it.size > 1 }
        .keys

    books.forEach { book ->
      when {
        book.deletedDate != null -> throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is already deleted")
        book.fileHash.isBlank() -> throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Book has no file hash")
        book.fileHash !in duplicateHashes -> throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Book is no longer a duplicate")
        book.path.notExists() -> throw ResponseStatusException(HttpStatus.CONFLICT, "Book file does not exist")
        !book.path.isWritable() -> throw ResponseStatusException(HttpStatus.CONFLICT, "Book file is not writable. Check the media volume permissions.")
      }
    }

    books.forEach { bookLifecycle.removeBookFromLibrary(it) }
  }

  @Operation(summary = "Get book details", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @GetMapping("api/v1/books/{bookId}")
  fun getBookById(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): BookDto =
    bookDtoRepository.findByIdOrNull(bookId, principal.user.id)?.let {
      contentRestrictionChecker.checkContentRestrictionBook(principal.user, it)

      it.restrictUrl(!principal.user.isAdmin)
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

  @Operation(summary = "Get previous book in series", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @GetMapping("api/v1/books/{bookId}/previous")
  fun getBookSiblingPrevious(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): BookDto {
    contentRestrictionChecker.checkContentRestrictionBook(principal.user, bookId)

    return bookDtoRepository
      .findPreviousInSeriesOrNull(bookId, principal.user.id)
      ?.restrictUrl(!principal.user.isAdmin)
      ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Get next book in series", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @GetMapping("api/v1/books/{bookId}/next")
  fun getBookSiblingNext(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): BookDto {
    contentRestrictionChecker.checkContentRestrictionBook(principal.user, bookId)

    return bookDtoRepository
      .findNextInSeriesOrNull(bookId, principal.user.id)
      ?.restrictUrl(!principal.user.isAdmin)
      ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "List book's readlists", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @GetMapping("api/v1/books/{bookId}/readlists")
  fun getReadListsByBookId(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable(name = "bookId") bookId: String,
  ): List<ReadListDto> {
    contentRestrictionChecker.checkContentRestrictionBook(principal.user, bookId)

    return readListRepository
      .findAllContainingBookId(bookId, SearchContext(principal.user))
      .map { it.toDto() }
  }

  @Operation(summary = "Get book's poster image", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @ApiResponse(content = [Content(schema = Schema(type = "string", format = "binary"))])
  @GetMapping(
    value = ["api/v1/books/{bookId}/thumbnail"],
    produces = [MediaType.IMAGE_JPEG_VALUE],
  )
  fun getBookThumbnail(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): ByteArray {
    contentRestrictionChecker.checkContentRestrictionBook(principal.user, bookId)

    return bookLifecycle.getThumbnailBytes(bookId)?.bytes ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Get book poster image", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @ApiResponse(content = [Content(schema = Schema(type = "string", format = "binary"))])
  @GetMapping(value = ["api/v1/books/{bookId}/thumbnails/{thumbnailId}"], produces = [MediaType.IMAGE_JPEG_VALUE])
  fun getBookThumbnailById(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable(name = "bookId") bookId: String,
    @PathVariable(name = "thumbnailId") thumbnailId: String,
  ): ByteArray {
    contentRestrictionChecker.checkContentRestrictionBook(principal.user, bookId)
    contentRestrictionChecker.checkContentRestrictionBookThumbnail(principal.user, thumbnailId)

    return bookLifecycle.getThumbnailBytesByThumbnailId(bookId, thumbnailId)?.bytes
      ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "List book posters", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @GetMapping(value = ["api/v1/books/{bookId}/thumbnails"], produces = [MediaType.APPLICATION_JSON_VALUE])
  fun getBookThumbnails(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable(name = "bookId") bookId: String,
  ): Collection<ThumbnailBookDto> {
    contentRestrictionChecker.checkContentRestrictionBook(principal.user, bookId)

    return thumbnailBookRepository
      .findAllByBookId(bookId)
      .map { it.toDto() }
  }

  @Operation(summary = "Add book poster", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @PostMapping(value = ["api/v1/books/{bookId}/thumbnails"], consumes = [MediaType.MULTIPART_FORM_DATA_VALUE])
  @PreAuthorize("hasRole('ADMIN')")
  fun addUserUploadedBookThumbnail(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable(name = "bookId") bookId: String,
    @RequestParam("file") file: MultipartFile,
    @RequestParam("selected") selected: Boolean = true,
  ): ThumbnailBookDto {
    val book = bookRepository.findByIdOrNull(bookId) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

    val mediaType = file.inputStream.buffered().use { contentDetector.detectMediaType(it) }
    if (!contentDetector.isImage(mediaType))
      throw ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE)

    return bookLifecycle
      .addThumbnailForBook(
        ThumbnailBook(
          bookId = book.id,
          thumbnail = file.bytes,
          type = ThumbnailBook.Type.USER_UPLOADED,
          selected = selected,
          fileSize = file.bytes.size.toLong(),
          mediaType = mediaType,
          dimension = imageAnalyzer.getDimension(file.inputStream.buffered()) ?: Dimension(0, 0),
        ),
        if (selected) MarkSelectedPreference.YES else MarkSelectedPreference.NO,
      ).toDto()
  }

  @Operation(summary = "Mark book poster as selected", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @PutMapping("api/v1/books/{bookId}/thumbnails/{thumbnailId}/selected")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun markBookThumbnailSelected(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable(name = "bookId") bookId: String,
    @PathVariable(name = "thumbnailId") thumbnailId: String,
  ) {
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      thumbnailBookRepository.findByIdOrNull(thumbnailId)?.let { poster ->
        if (poster.bookId != book.id) throw ResponseStatusException(HttpStatus.BAD_REQUEST)
        thumbnailBookRepository.markSelected(poster)
        eventPublisher.publishEvent(DomainEvent.ThumbnailBookAdded(poster.copy(selected = true)))
      } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Delete book poster", description = "Only uploaded posters can be deleted.", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @DeleteMapping("api/v1/books/{bookId}/thumbnails/{thumbnailId}")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun deleteUserUploadedBookThumbnail(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable(name = "bookId") bookId: String,
    @PathVariable(name = "thumbnailId") thumbnailId: String,
  ) {
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      thumbnailBookRepository.findByIdOrNull(thumbnailId)?.let { poster ->
        if (poster.bookId != book.id) throw ResponseStatusException(HttpStatus.BAD_REQUEST)
        try {
          bookLifecycle.deleteThumbnailForBook(poster)
        } catch (e: IllegalArgumentException) {
          throw ResponseStatusException(HttpStatus.BAD_REQUEST, e.message)
        }
      } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "List book pages", tags = [OpenApiConfiguration.TagNames.BOOK_PAGES])
  @GetMapping("api/v1/books/{bookId}/pages")
  fun getBookPages(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): List<PageDto> =
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      contentRestrictionChecker.checkContentRestrictionBook(principal.user, book)

      val media = mediaRepository.findById(book.id)
      when (media.status) {
        Media.Status.UNKNOWN -> throw ResponseStatusException(HttpStatus.NOT_FOUND, "Book has not been analyzed yet")
        Media.Status.OUTDATED -> throw ResponseStatusException(
          HttpStatus.NOT_FOUND,
          "Book is outdated and must be re-analyzed",
        )

        Media.Status.ERROR -> throw ResponseStatusException(HttpStatus.NOT_FOUND, "Book analysis failed")
        Media.Status.UNSUPPORTED -> throw ResponseStatusException(HttpStatus.NOT_FOUND, "Book format is not supported")
        Media.Status.READY -> {
          val pages = if (media.profile == MediaProfile.PDF) bookAnalyzer.getPdfPagesDynamic(media) else media.pages
          pages.mapIndexed { index, bookPage ->
            PageDto(
              number = index + 1,
              fileName = bookPage.fileName,
              mediaType = bookPage.mediaType,
              width = bookPage.dimension?.width,
              height = bookPage.dimension?.height,
              sizeBytes = bookPage.fileSize,
            )
          }
        }
      }
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

  @Operation(summary = "Get book page image", tags = [OpenApiConfiguration.TagNames.BOOK_PAGES])
  @ApiResponse(content = [Content(mediaType = "image/*", schema = Schema(type = "string", format = "binary"))])
  @GetMapping(
    value = ["api/v1/books/{bookId}/pages/{pageNumber}"],
    produces = [MediaType.ALL_VALUE],
  )
  @PreAuthorize("hasRole('PAGE_STREAMING')")
  fun getBookPageByNumber(
    @AuthenticationPrincipal principal: TalesPrincipal,
    request: ServletWebRequest,
    @PathVariable bookId: String,
    @PathVariable pageNumber: Int,
    @Parameter(
      description = "Convert the image to the provided format.",
      schema = Schema(allowableValues = ["jpeg", "png"]),
    )
    @RequestParam(value = "convert", required = false)
    convertTo: String?,
    @Parameter(description = "If set to true, pages will start at index 0. If set to false, pages will start at index 1.")
    @RequestParam(value = "zero_based", defaultValue = "false")
    zeroBasedIndex: Boolean,
    @Parameter(description = "Some very limited server driven content negotiation is handled. If a book is a PDF book, and the Accept header contains 'application/pdf' as a more specific type than other 'image/' types, a raw PDF page will be returned.")
    @RequestHeader(HttpHeaders.ACCEPT, required = false)
    acceptHeaders: MutableList<MediaType>?,
    @RequestParam(value = "contentNegotiation", defaultValue = "true")
    contentNegotiation: Boolean,
  ): ResponseEntity<ByteArray> = commonBookController.getBookPageInternal(bookId, if (zeroBasedIndex) pageNumber + 1 else pageNumber, convertTo, request, principal, if (contentNegotiation) acceptHeaders else null)

  @Operation(summary = "Get book page thumbnail", description = "The image is resized to 300px on the largest dimension.", tags = [OpenApiConfiguration.TagNames.BOOK_PAGES])
  @ApiResponse(content = [Content(schema = Schema(type = "string", format = "binary"))])
  @GetMapping(
    value = ["api/v1/books/{bookId}/pages/{pageNumber}/thumbnail"],
    produces = [MediaType.IMAGE_JPEG_VALUE],
  )
  fun getBookPageThumbnailByNumber(
    @AuthenticationPrincipal principal: TalesPrincipal,
    request: WebRequest,
    @PathVariable bookId: String,
    @PathVariable pageNumber: Int,
  ): ResponseEntity<ByteArray> =
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      val media = mediaRepository.findById(bookId)
      if (request.checkNotModified(getBookLastModified(media))) {
        return@let ResponseEntity
          .status(HttpStatus.NOT_MODIFIED)
          .setImageLastModified(media)
          .body(ByteArray(0))
      }

      contentRestrictionChecker.checkContentRestrictionBook(principal.user, book)

      try {
        val pageContent = bookLifecycle.getBookPage(book, pageNumber, resizeTo = 300)

        ResponseEntity
          .ok()
          .contentType(getMediaTypeOrDefault(pageContent.mediaType))
          .setImageLastModified(media)
          .body(pageContent.bytes)
      } catch (ex: IndexOutOfBoundsException) {
        throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Page number does not exist")
      } catch (ex: ImageConversionException) {
        throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
      } catch (ex: MediaNotReadyException) {
        throw ResponseStatusException(HttpStatus.NOT_FOUND, "Book analysis failed")
      } catch (ex: NoSuchFileException) {
        logger.warn { "Book file not found: bookId=${book.id}, errorType=${ex.javaClass.simpleName}" }
        throw ResponseStatusException(HttpStatus.NOT_FOUND, "File not found, it may have moved")
      }
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

  @Operation(summary = "Get book's WebPub manifest", tags = [OpenApiConfiguration.TagNames.BOOK_WEBPUB])
  @GetMapping(
    value = ["api/v1/books/{bookId}/manifest"],
    produces = [MEDIATYPE_WEBPUB_JSON_VALUE, MEDIATYPE_DIVINA_JSON_VALUE],
  )
  fun getBookWebPubManifest(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): ResponseEntity<WPPublicationDto> {
    val manifest = commonBookController.getWebPubManifestInternal(principal, bookId, webPubGenerator)
    return ResponseEntity
      .ok()
      .contentType(manifest.mediaType)
      .body(manifest)
  }

  @Operation(summary = "List book's positions", description = "The Positions API is a proposed standard for OPDS 2 and Readium. It is used by the Epub Reader.", tags = [OpenApiConfiguration.TagNames.BOOK_WEBPUB])
  @GetMapping(
    value = ["api/v1/books/{bookId}/positions"],
    produces = [MEDIATYPE_POSITION_LIST_JSON_VALUE],
  )
  fun getBookPositions(
    request: HttpServletRequest,
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): ResponseEntity<R2Positions> =
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      val media = mediaRepository.findById(book.id)

      if (ServletWebRequest(request).checkNotModified(getBookLastModified(media))) {
        return ResponseEntity
          .status(HttpStatus.NOT_MODIFIED)
          .setNotModified(media)
          .body(null)
      }

      contentRestrictionChecker.checkContentRestrictionBook(principal.user, book)

      val extension =
        mediaRepository.findExtensionByIdOrNull(book.id) as? MediaExtensionEpub
          ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

      ResponseEntity
        .ok()
        .contentType(MEDIATYPE_POSITION_LIST_JSON)
        .setNotModified(media)
        .body(R2Positions(extension.positions.size, extension.positions))
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

  @Operation(summary = "Get book's WebPub manifest (Epub)", tags = [OpenApiConfiguration.TagNames.BOOK_WEBPUB])
  @GetMapping(
    value = ["api/v1/books/{bookId}/manifest/epub"],
    produces = [MEDIATYPE_WEBPUB_JSON_VALUE],
  )
  fun getBookWebPubManifestEpub(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): WPPublicationDto = commonBookController.getWebPubManifestEpubInternal(principal, bookId, webPubGenerator)

  @Operation(summary = "Get book's WebPub manifest (PDF)", tags = [OpenApiConfiguration.TagNames.BOOK_WEBPUB])
  @GetMapping(
    value = ["api/v1/books/{bookId}/manifest/pdf"],
    produces = [MEDIATYPE_WEBPUB_JSON_VALUE],
  )
  fun getBookWebPubManifestPdf(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): WPPublicationDto = commonBookController.getWebPubManifestPdfInternal(principal, bookId, webPubGenerator)

  @Operation(summary = "Get book's WebPub manifest (DiViNa)", tags = [OpenApiConfiguration.TagNames.BOOK_WEBPUB])
  @GetMapping(
    value = ["api/v1/books/{bookId}/manifest/divina"],
    produces = [MEDIATYPE_DIVINA_JSON_VALUE],
  )
  fun getBookWebPubManifestDivina(
    @AuthenticationPrincipal principal: TalesPrincipal,
    @PathVariable bookId: String,
  ): WPPublicationDto = commonBookController.getWebPubManifestDivinaInternal(principal, bookId, webPubGenerator)

  @Operation(summary = "Analyze book", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PostMapping("api/v1/books/{bookId}/analyze")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun bookAnalyze(
    @PathVariable bookId: String,
  ) {
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      taskEmitter.analyzeBook(book, HIGH_PRIORITY)
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Refresh book metadata", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PostMapping("api/v1/books/{bookId}/metadata/refresh")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun bookRefreshMetadata(
    @PathVariable bookId: String,
  ) {
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      taskEmitter.refreshBookMetadata(book, priority = HIGH_PRIORITY)
      taskEmitter.refreshBookLocalArtwork(book, priority = HIGH_PRIORITY)
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Update book metadata", description = "Set a field to null to unset the metadata. You can omit fields you don't want to update.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PatchMapping("api/v1/books/{bookId}/metadata")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun updateBookMetadata(
    @PathVariable bookId: String,
    @Parameter(description = "Metadata fields to update. Set a field to null to unset the metadata. You can omit fields you don't want to update.")
    @Valid
    @RequestBody
    newMetadata: BookMetadataUpdateDto,
  ) = bookMetadataRepository.findByIdOrNull(bookId)?.let { existing ->
    val updated = existing.patch(newMetadata)
    bookMetadataRepository.update(updated)

    bookRepository.findByIdOrNull(bookId)?.let { updatedBook ->
      taskEmitter.aggregateSeriesMetadata(updatedBook.seriesId)
      updatedBook.let { eventPublisher.publishEvent(DomainEvent.BookUpdated(it)) }
    }
  } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

  @Operation(summary = "Update book metadata in bulk", description = "Set a field to null to unset the metadata. You can omit fields you don't want to update.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PatchMapping("api/v1/books/metadata")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun updateBookMetadataByBatch(
    @Parameter(description = "A map of book IDs which values are the metadata fields to update. Set a field to null to unset the metadata. You can omit fields you don't want to update.")
    @Valid
    @RequestBody
    newMetadatas: Map<String, BookMetadataUpdateDto>,
  ) {
    val updatedBooks =
      newMetadatas.mapNotNull { (bookId, newMetadata) ->
        bookMetadataRepository.findByIdOrNull(bookId)?.let { existing ->
          val updated = existing.patch(newMetadata)
          bookMetadataRepository.update(updated)

          bookRepository.findByIdOrNull(bookId)
        }
      }

    updatedBooks.forEach { eventPublisher.publishEvent(DomainEvent.BookUpdated(it)) }
    updatedBooks.map { it.seriesId }.distinct().forEach { taskEmitter.aggregateSeriesMetadata(it) }
  }

  @Operation(summary = "Mark book's read progress", description = "Mark book as read and/or change page progress.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @PatchMapping("api/v1/books/{bookId}/read-progress")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun markBookReadProgress(
    @PathVariable bookId: String,
    @Parameter(description = "page can be omitted if completed is set to true. completed can be omitted, and will be set accordingly depending on the page passed and the total number of pages in the book.")
    @Valid
    @RequestBody
    readProgress: ReadProgressUpdateDto,
    @AuthenticationPrincipal principal: TalesPrincipal,
  ) {
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      contentRestrictionChecker.checkContentRestrictionBook(principal.user, book)

      try {
        if (readProgress.completed != null && readProgress.completed)
          bookLifecycle.markReadProgressCompleted(book.id, principal.user)
        else
          bookLifecycle.markReadProgress(book, principal.user, readProgress.page!!)
      } catch (e: IllegalArgumentException) {
        throw ResponseStatusException(HttpStatus.BAD_REQUEST, e.message)
      }
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Mark book as unread", description = "Mark book as unread", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @DeleteMapping("api/v1/books/{bookId}/read-progress")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  fun deleteBookReadProgress(
    @PathVariable bookId: String,
    @AuthenticationPrincipal principal: TalesPrincipal,
  ) {
    bookRepository.findByIdOrNull(bookId)?.let { book ->
      contentRestrictionChecker.checkContentRestrictionBook(principal.user, book)

      bookLifecycle.deleteReadProgress(book, principal.user)
    } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
  }

  @Operation(summary = "Import books", tags = [OpenApiConfiguration.TagNames.BOOK_IMPORT])
  @PostMapping("api/v1/books/import")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun importBooks(
    @RequestBody bookImportBatch: BookImportBatchDto,
  ) {
    bookImportBatch.books.forEach {
      try {
        taskEmitter.importBook(
          sourceFile = it.sourceFile,
          seriesId = it.seriesId,
          copyMode = bookImportBatch.copyMode,
          destinationName = it.destinationName,
          upgradeBookId = it.upgradeBookId,
          priority = HIGHEST_PRIORITY,
        )
      } catch (e: Exception) {
        logger.error { "Error while creating import task: seriesId=${it.seriesId}, errorType=${e.javaClass.simpleName}" }
      }
    }
  }

  @Operation(summary = "Remove book from library", description = "Remove the book from the library. The file on disk is never touched.", tags = [OpenApiConfiguration.TagNames.BOOKS])
  @DeleteMapping("api/v1/books/{bookId}/file")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun deleteBookFile(
    @PathVariable bookId: String,
  ) {
    taskEmitter.deleteBook(
      bookId = bookId,
      priority = HIGHEST_PRIORITY,
    )
  }

  @Operation(summary = "Regenerate books posters", tags = [OpenApiConfiguration.TagNames.BOOK_POSTER])
  @PutMapping("api/v1/books/thumbnails")
  @PreAuthorize("hasRole('ADMIN')")
  @ResponseStatus(HttpStatus.ACCEPTED)
  fun booksRegenerateThumbnails(
    @RequestParam(name = "for_bigger_result_only", required = false) forBiggerResultOnly: Boolean = false,
  ) {
    taskEmitter.findBookThumbnailsToRegenerate(forBiggerResultOnly, LOWEST_PRIORITY)
  }
}
