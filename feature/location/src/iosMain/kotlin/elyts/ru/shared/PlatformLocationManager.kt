package elyts.ru.shared
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
actual class LocationManager actual constructor() {
    @Composable
    actual fun GetLocationCity(onCity: (String?) -> Unit) {
        LaunchedEffect(Unit) { onCity("Город демо") }
    }
}
