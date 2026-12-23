package dimensions

import androidx.compose.runtime.staticCompositionLocalOf

fun getAppDimensions(
    value2: Int = 2,
    value4: Int = 4,
    value6: Int = 6,
    value8: Int = 8,
    value10: Int = 10,
    value12: Int = 12,
    value14: Int = 14,
    value16: Int = 16,
    value18: Int = 18,
    value22: Int = 22,
    value24: Int = 24,
    value26: Int = 26,
    value32: Int = 32,
    value40: Int = 40,
    value48: Int = 48,
): AppDimensions {
    return AppDimensions(
        value2 = value2,
        value4 = value4,
        value6 = value6,
        value8 = value8,
        value10 = value10,
        value12 = value12,
        value14 = value14,
        value16 = value16,
        value18 = value18,
        value22 = value22,
        value24 = value24,
        value26 = value26,
        value32 = value32,
        value40 = value40,
        value48 = value48,
    )
}

class AppDimensions(
    val value2: Int,
    val value4: Int,
    val value6: Int,
    val value8: Int,
    val value10: Int,
    val value12: Int,
    val value14: Int,
    val value16: Int,
    val value18: Int,
    val value22: Int,
    val value24: Int,
    val value26: Int,
    val value32: Int,
    val value40: Int,
    val value48: Int,
)


val LocalDimensionsProvider = staticCompositionLocalOf { getAppDimensions() }