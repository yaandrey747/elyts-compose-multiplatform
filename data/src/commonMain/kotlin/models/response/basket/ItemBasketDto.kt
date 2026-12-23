package models.response.basket

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import models.Currency
import models.response.product.ProductSizeDto

@Serializable
data class ItemBasketDto(
    val id: String? = null,
    @SerialName("basket_item_id")
    val basketItemId: String? = null,
    @SerialName("image_url")
    val imageUrl: String? = null,
    val title: String? = null,
    @SerialName("fashion_year")
    val fashionYear: String? = null,
    val model: String? = null,
    val code: String? = null,
    val sizes: List<ProductSizeDto>? = null,
    val price: Double? = null,
    @SerialName("discount_price")
    val discountPrice: Double? = null,
    val discount: List<Double>? = null,
    val cashback: Double? = null,
    val currency: Currency? = null,
    @SerialName("is_favorite")
    val isFavorite: Boolean? = null,
    @SerialName("is_last_size")
    val isLastSize: Boolean? = null,
)