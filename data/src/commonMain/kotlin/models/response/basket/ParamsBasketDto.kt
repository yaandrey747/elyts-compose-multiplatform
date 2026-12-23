package models.response.basket

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ParamsBasketDto(
    val title: String? = null,
    val value: String? = null,
    val color: String? = null,
    val bold: Boolean? = null,
    @SerialName("show_currency")
    val showCurrency: Boolean? = null,
)