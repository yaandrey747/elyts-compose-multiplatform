package models.response.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductSizeDto(
    val id: String? = null,
    val title: String? = null,
    @SerialName("title_size_first")
    val titleSizeFirst: String? = null,
    @SerialName("title_size_second")
    val titleSizeSecond: String? = null,
    val subscribe: Boolean? = null,
    val text: String? = null,
    @SerialName("text_color")
    val textColor: String? = null,
    @SerialName("unit_first")
    val unitFirst: String? = null,
    @SerialName("unit_second")
    val unitSecond: String? = null,
    val unit: String? = null,
)