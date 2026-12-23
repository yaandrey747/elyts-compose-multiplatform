package elyts.ru.shared

import androidx.compose.runtime.Composable

expect class LocationManager() {
    @Composable
    fun GetLocationCity(onCity: (String?) -> Unit)
}