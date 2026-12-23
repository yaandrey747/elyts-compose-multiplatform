package models

import kotlinx.serialization.Serializable

@Serializable
data class Measurement(
    val title: String,
    val value: String
)
