package models

import kotlinx.serialization.Serializable

@Serializable
data class OtherPhoto(
    val id: String,
    val imageUrl: String
)