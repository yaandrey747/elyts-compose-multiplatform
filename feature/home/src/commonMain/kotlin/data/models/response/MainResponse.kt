package data.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import models.response.product.ProductDto

@Serializable
data class MainResponse(
    @SerialName("elyts_style")
    val elytsStyle: List<ProductDto>? = null,
    @SerialName("elyts_style_category_id")
    val elytsStyleCategoryId: String? = null,
    @SerialName("for_you")
    val forYou: List<BannerDto>? = null,
    val main: List<BannerDto>? = null,
    @SerialName("new_brands")
    val newBrands: List<BannerDto>? = null,
    val secondary: List<BannerDto>? = null,
)