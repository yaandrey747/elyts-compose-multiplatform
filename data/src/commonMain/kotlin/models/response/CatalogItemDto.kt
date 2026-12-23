package models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CatalogItemDto(
    val id: String?,
    @SerialName("count_items") val countItems: String?,
    @SerialName("image_url") val imageUrl: String?,
    @SerialName("sub_select") val subSelect: Boolean?,
    val title: String?
)