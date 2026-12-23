package models

import kotlinx.serialization.Serializable

@Serializable
data class FashionYearUrl(
    val propId: String,
    val value: String,
)
