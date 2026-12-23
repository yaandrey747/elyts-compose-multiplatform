package models.basket

import kotlinx.serialization.Serializable
import models.Currency
import models.product.CommonProduct
import models.product.Product
import models.product.ProductSize

@Serializable
data class ItemBasket(
    val basketItemId: String,
    override val imagesUrls: List<String>,
    override val isAvailableToBuy: Boolean,
    override val id: String,
    override val title: String,
    override val cashback: Double,
    override val code: String,
    override val currency: Currency,
    override val discount: List<Double>,
    override val discountPrice: Double,
    override val fashionYear: String,
    override val imageUrl: String,
    override val isFavorite: Boolean,
    val isLastSize: Boolean,
    override val model: String,
    override val price: Double,
    override val sizes: List<ProductSize>,
) : CommonProduct {

    fun convertToProduct() = Product(
        id = id,
        title = title,
        cashback = cashback,
        code = code,
        currency = currency,
        discount = discount,
        discountPrice = discountPrice,
        fashionYear = fashionYear,
        imageUrl = imageUrl,
        imagesUrls = imagesUrls,
        isAvailableToBuy = isAvailableToBuy,
        isFavorite = isFavorite,
        model = model,
        price = price,
        sizes = sizes,
    )
}