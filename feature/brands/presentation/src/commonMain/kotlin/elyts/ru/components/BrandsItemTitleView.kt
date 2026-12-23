package elyts.ru.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import shared.AppTheme

@Composable
internal fun BrandsItemTitleView(
    title: String,
    modifier: Modifier
) {
    Text(
        text = title,
        modifier = modifier,
        color = AppTheme.colors.neutral500,
        style = AppTheme.typography.h4
    )
}