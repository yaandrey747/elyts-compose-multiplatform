package models.basket

import kotlinx.serialization.Serializable

@Serializable
data class ParamsBasket(
    val title: String,
    val value: String,
    val color: String,
    val bold: Boolean,
    val showCurrency: Boolean
)