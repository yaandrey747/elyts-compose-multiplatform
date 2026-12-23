package models

import kotlinx.serialization.Serializable

@Serializable
internal data class DescriptionTabDto(
    val title: String,
    val elements: List<String>,
)
