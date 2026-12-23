package models

import kotlinx.serialization.Serializable

@Serializable
data class OtherColor(
    val id: String,
    val colorHex: String,
    val colorValue: String,
    val colorXml: String,
    val imageUrl: String,
    val selected: Boolean = false,
)