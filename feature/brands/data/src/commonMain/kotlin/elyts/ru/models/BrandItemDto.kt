package elyts.ru.models

import kotlinx.serialization.Serializable

@Serializable
internal data class BrandItemDto(
    val letter: String?,
    val elements: List<BrandElementDto>?
)
