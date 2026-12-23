package models

import kotlinx.serialization.Serializable

@Serializable
data class Detali(
    val title: String,
    val value: String
)