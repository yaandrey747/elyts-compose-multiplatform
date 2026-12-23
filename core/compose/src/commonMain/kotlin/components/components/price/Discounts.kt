package components.components.price

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import shared.AppTheme

@Composable
fun Discounts(
    discountList: List<String>,
    modifier: Modifier = Modifier,
) {
    Text(
        text = if (discountList.size > 1) {
            discountList.joinToString(separator = "+") { it }
        } else {
            discountList[0]
        },
        modifier = modifier,
        color = AppTheme.colors.error500,
        style = AppTheme.typography.text_12,
    )
}