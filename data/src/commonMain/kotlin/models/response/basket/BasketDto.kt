package models.response.basket

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import models.Currency

@Serializable
data class BasketDto(
    val price: Double? = null,
    @SerialName("discount_price")
    val discountPrice: Double? = null,
    @SerialName("total_price")
    val totalPrice: Double? = null,
    val cashback: Double? = null,
    @SerialName("text_bottom")
    val textBottom: String? = null,
    val currency: Currency? = null,
    @SerialName("is_promocode_applied")
    val isPromoCodeApplied: Boolean? = null,
    val params: List<ParamsBasketDto>? = null,
    val items: List<ItemBasketDto>? = null,
    @SerialName("coupon_result_text")
    val couponResultText: String? = null,
)