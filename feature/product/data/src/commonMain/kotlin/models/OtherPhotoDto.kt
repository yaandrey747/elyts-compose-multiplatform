package models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class OtherPhotoDto(
    val id: String? = null,
    @SerialName("image_url") val imageUrl: String? = null,
)