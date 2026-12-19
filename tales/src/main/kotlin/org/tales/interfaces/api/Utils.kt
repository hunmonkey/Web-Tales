package org.tales.interfaces.api

import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.http.ResponseEntity
import org.tales.domain.model.Media
import org.tales.infrastructure.web.setCachePrivate
import java.time.ZoneOffset

/**
 * Sent with page content served inline. A page is whatever bytes the book holds (an SVG, or
 * HTML wearing an image name), so opened directly it must not get to run script on this origin.
 */
const val PAGE_CONTENT_SECURITY_POLICY = "default-src 'none'; style-src 'unsafe-inline'; sandbox"

fun getBookLastModified(media: Media) = media.lastModifiedDate.toInstant(ZoneOffset.UTC).toEpochMilli()

fun ResponseEntity.BodyBuilder.setNotModified(media: Media): ResponseEntity.BodyBuilder = this.setCachePrivate().lastModified(getBookLastModified(media))

/**
 * Sets the same validator as [setNotModified] but no `Cache-Control`, leaving that to the image
 * cache mapping in `WebMvcConfiguration`.
 *
 * A `Cache-Control` set here would not replace the one the interceptor already wrote: response
 * entity headers are added to the servlet response, not set on it, so the two would both be sent
 * and the interceptor's value would be the one that counts.
 *
 * Only for page images - not for manifests, positions or EPUB resources, which the reader has to
 * see the current version of.
 */
fun ResponseEntity.BodyBuilder.setImageLastModified(media: Media): ResponseEntity.BodyBuilder = this.lastModified(getBookLastModified(media))

fun unpackPageParams(
  unpaged: Boolean,
  page: Pageable,
): Pageable =
  if (unpaged)
    Pageable.unpaged()
  else
    PageRequest.of(
      page.pageNumber,
      page.pageSize,
    )
