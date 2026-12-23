package models.response.product

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import models.Currency

@Serializable
data class ProductDto(
    val id: String? = null,
    val cashback: Double? = null,
    val code: String? = null,
    val currency: Currency? = null,
    val discount: List<Double>? = null,
    @SerialName("discount_price")
    val discountPrice: Double? = null,
    @SerialName("fashion_year")
    val fashionYear: String? = null,
    @SerialName("image_url")
    val imageUrl: String? = null,
    @SerialName("images_urls")
    val imagesUrls: List<String>? = null,
    @SerialName("is_available_to_buy")
    val isAvailableToBuy: Boolean? = null,
    @SerialName("is_favorite")
    val isFavorite: Boolean? = null,
    @SerialName("is_last_size")
    val isLastSize: Boolean? = null,
    val model: String? = null,
    val price: Double? = null,
    val sizes: List<ProductSizeDto>? = null,
    val title: String? = null
)