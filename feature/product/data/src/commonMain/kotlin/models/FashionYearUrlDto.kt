package models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class FashionYearUrlDto(
    @SerialName("prop_id")
    val propId: String,
    val value: String
)
