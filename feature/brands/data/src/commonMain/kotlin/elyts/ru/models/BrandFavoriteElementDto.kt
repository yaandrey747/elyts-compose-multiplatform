package elyts.ru.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class BrandFavoriteElementDto(
    val id: String?,
    val title: String?,
    @SerialName("image_url")
    val imageUrl: String?
)
