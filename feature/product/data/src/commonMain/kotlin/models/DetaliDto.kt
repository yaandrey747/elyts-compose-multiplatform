package models

import kotlinx.serialization.Serializable

@Serializable
internal data class DetaliDto(
    val title: String? = null,
    val value: String? = null,
)