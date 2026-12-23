package models

import kotlinx.serialization.Serializable

@Serializable
data class CityItem(
    val id: String,
    val title: String,
    val region: String
) {
    companion object {
        val MoscowCity = CityItem(
            id = "0000073738",
            title = "Москва",
            region = "Московская область, Центр, Россия"
        )
    }
}
