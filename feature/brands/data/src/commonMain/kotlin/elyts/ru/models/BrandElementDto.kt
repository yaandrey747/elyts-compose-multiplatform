package elyts.ru.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class BrandElementDto(
    val id: String? = null,
    val title: String? = null,
    @SerialName("image_url")
    val imageUrl: String? = null,
)
