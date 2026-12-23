package components.components.price

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import shared.AppTheme

@Composable
fun Price(
    price: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = price,
        modifier = modifier,
        color = AppTheme.colors.neutral500,
        style = AppTheme.typography.h5
    )
}