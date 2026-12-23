package components.components.price

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import shared.AppTheme

@Composable
fun PriceLine(
    price: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = price,
        modifier = modifier,
        textDecoration = TextDecoration.LineThrough,
        color = AppTheme.colors.neutral300,
        style = AppTheme.typography.text_12
    )
}