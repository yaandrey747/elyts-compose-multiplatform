package models.response

import kotlinx.serialization.Serializable

@Serializable
data class TabCategoryItemDto(
    val id: String? = null,
    val title: String? = null
)