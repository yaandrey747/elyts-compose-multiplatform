package components.components.price

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import shared.AppTheme

@Composable
fun DiscountPrice(
    discountPrice: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = discountPrice,
        modifier = modifier,
        color = AppTheme.colors.error500,
        style = AppTheme.typography.h5
    )
}