package typography

import dimensions.AppDimensions
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import dimensions.getAppDimensions
import shared.AppTheme

val LocalTypographyProvider = staticCompositionLocalOf { getAppTypography(getAppDimensions()) }

fun getAppTypography(
    dimensions: AppDimensions,
    typography: Typography = object : Typography {
        override val fontFamily: FontFamily
            get() = AppTheme.getDefaultFamily()

        override val title_3: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value32.sp
        )
        override val h1: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value26.sp
        )
        override val h2: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value24.sp
        )
        override val h3: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value22.sp
        )
        override val h4: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value18.sp
        )
        override val h5: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value16.sp
        )
        override val h6: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value14.sp
        )
        override val text_16: TextStyle = TextStyle(
            fontWeight = FontWeight.Normal, fontFamily = fontFamily, fontSize = dimensions.value16.sp
        )
        override val text_14: TextStyle = TextStyle(
            fontWeight = FontWeight.Normal, fontFamily = fontFamily, fontSize = dimensions.value14.sp
        )
        override val text_12: TextStyle = TextStyle(
            fontWeight = FontWeight.Normal, fontFamily = fontFamily, fontSize = dimensions.value12.sp
        )
        override val text_10: TextStyle = TextStyle(
            fontWeight = FontWeight.Normal, fontFamily = fontFamily, fontSize = dimensions.value10.sp
        )
        override val button: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value14.sp
        )
        override val button_xs: TextStyle = TextStyle(
            fontWeight = FontWeight.Medium, fontFamily = fontFamily, fontSize = dimensions.value12.sp
        )
        override val caption_10: TextStyle = TextStyle(
            fontWeight = FontWeight.Normal, fontFamily = fontFamily, fontSize = dimensions.value10.sp
        )
    }
): Typography {
    return typography
}

class AppTypography(
    override val fontFamily: FontFamily,
    override val title_3: TextStyle,
    override val h1: TextStyle,
    override val h2: TextStyle,
    override val h3: TextStyle,
    override val h4: TextStyle,
    override val h5: TextStyle,
    override val h6: TextStyle,
    override val text_16: TextStyle,
    override val text_14: TextStyle,
    override val text_12: TextStyle,
    override val text_10: TextStyle,
    override val button: TextStyle,
    override val button_xs: TextStyle,
    override val caption_10: TextStyle
) : Typography

interface Typography {
    val fontFamily: FontFamily
    val title_3: TextStyle
    val h1: TextStyle
    val h2: TextStyle
    val h3: TextStyle
    val h4: TextStyle
    val h5: TextStyle
    val h6: TextStyle
    val text_16: TextStyle
    val text_14: TextStyle
    val text_12: TextStyle
    val text_10: TextStyle
    val button: TextStyle
    val button_xs: TextStyle
    val caption_10: TextStyle
}