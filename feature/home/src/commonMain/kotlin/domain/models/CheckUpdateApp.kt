package domain.models

import androidx.compose.runtime.Immutable

@Immutable
data class CheckUpdateApp(
    val linkApp: String,
    val textUpdate: String,
    val critical: Boolean
)
