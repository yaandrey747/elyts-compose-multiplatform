package elyts.ru.models

import androidx.compose.runtime.Immutable

@Immutable
data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val cityName: String?
)
