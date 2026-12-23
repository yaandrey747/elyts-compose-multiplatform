package elyts.ru.models

import androidx.compose.runtime.Immutable
import models.CityItem

@Immutable
interface SearchCityStateData {
    val cityName: String
    val cityItem: CityItem?
}