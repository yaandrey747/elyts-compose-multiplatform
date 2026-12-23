package models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Currency(val sign: String) {
    @SerialName("RUB") RUB ("₽"),
    @SerialName("EUR") EUR ("€"),
    @SerialName("USD") USD ("$")
}