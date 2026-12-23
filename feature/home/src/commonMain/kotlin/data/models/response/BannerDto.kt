package data.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BannerDto(
    val id: String?,
    @SerialName("brand_id")
    val brandId: String?,
    val cat: String?,
    @SerialName("image_url")
    val imageUrl: String?,
    val title: String?,
    val url: String?
)
