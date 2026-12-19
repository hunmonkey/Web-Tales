package org.tales.shelfview.domain.persistence

interface ShelfViewBookStateRepository {
  /**
   * Re-points every reader's position, bookmarks, highlights and per-book settings from one
   * book to another. For a file the scanner re-added under a new id (a rename or a move):
   * these rows hang off the book id, so deleting the old book would take them with it.
   */
  fun moveBookState(
    fromBookId: String,
    toBookId: String,
  )
}
