package models

import kotlinx.serialization.Serializable

@Serializable
data class DescriptionTab(
    val title: String,
    val elements: List<String>
)
