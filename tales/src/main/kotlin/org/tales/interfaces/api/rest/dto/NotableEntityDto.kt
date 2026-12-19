package org.tales.interfaces.api.rest.dto

import org.tales.domain.model.NotableEntity

data class NotableEntityDto(
  val kind: String,
  val name: String,
)

fun NotableEntity.toDto() = NotableEntityDto(kind, name)
