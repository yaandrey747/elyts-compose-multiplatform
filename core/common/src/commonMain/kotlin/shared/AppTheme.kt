package shared

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import colors.AppColors
import colors.LocalColorProvider
import dimensions.AppDimensions
import dimensions.LocalDimensionsProvider
import elyts.core.common.generated.resources.Res
import typography.LocalTypographyProvider
import typography.Typography
import kotlin.properties.Delegates

enum class Device {
    Phone,
    Tablet,
    LargeScreen,
    Unknown
}

val LocalThemeIsDark = compositionLocalOf { mutableStateOf(true) }
val LocalDeviceProvider = staticCompositionLocalOf<Device> { error("Device not provider") }
val LocalScreenSize = compositionLocalOf { mutableStateOf(IntSize.Zero) }
val LocalBottomNavVisibility = compositionLocalOf { mutableStateOf(false) }
val LocalSystemAppearanceState = compositionLocalOf { mutableStateOf(false) }
val LocalPlatformIsIos = staticCompositionLocalOf<Boolean> { error("Device not provider") }

@Composable
expect fun SystemAppearance(isDark: Boolean)

object AppTheme {
    @Stable
    private var defaultFontFamily: FontFamily by Delegates.notNull()

    fun getDefaultFamily(): FontFamily = defaultFontFamily

    @Composable
    fun initDefaultFont() {
        defaultFontFamily = FontFamily.Default
    }

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypographyProvider.current

    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalColorProvider.current

    val dimensions: AppDimensions
        @Composable
        @ReadOnlyComposable
        get() = LocalDimensionsProvider.current
}