package elyts.ru.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import models.CityItem
import shared.AppTheme

@Composable
internal fun CityRecommendedItemView(
    item: CityItem,
    modifier: Modifier,
    onClick: (item: CityItem) -> Unit
) {
    Text(
        text = item.title,
        modifier = modifier
            .height(26.dp)
            .rippleClickable(onClick = { onClick(item) })
            .padding(vertical = 4.dp),
        style = AppTheme.typography.h6
    )
}