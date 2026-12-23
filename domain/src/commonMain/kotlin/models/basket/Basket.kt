package models.basket

import kotlinx.serialization.Serializable
import models.Currency

@Serializable
data class Basket(
    val price: Double,
    val discountPrice: Double,
    val totalPrice: Double,
    val cashback: Double,
    val textBottom: String,
    val currency: Currency,
    val isPromoCodeApplied: Boolean,
    val params: List<ParamsBasket>,
    val items: List<ItemBasket>,
    val couponResultText: String?
)