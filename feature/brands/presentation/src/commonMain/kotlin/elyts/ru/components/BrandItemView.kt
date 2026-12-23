package elyts.ru.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_heart
import elyts.core.common.generated.resources.ic_heart_filled_m
import components.components.HSpacer
import elyts.ru.models.BrandUI
import org.jetbrains.compose.resources.painterResource
import shared.AppTheme

@Composable
internal fun BrandItemView(
    item: BrandUI.BrandItem,
    modifier: Modifier = Modifier,
    onItemClickFavorite: (BrandUI.BrandItem) -> Unit,
    onItemClick: (BrandUI.BrandItem) -> Unit
) {
    Row(
        modifier = modifier.rippleClickable { onItemClick(item) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { onItemClickFavorite(item) },
            modifier = Modifier.size(36.dp)
        ) {
            Image(
                painter = painterResource(
                    if (item.isFavorite) {
                        Res.drawable.ic_heart_filled_m
                    } else {
                        Res.drawable.ic_heart
                    }
                ),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }

        HSpacer(6)

        Text(
            text = item.title,
            color = AppTheme.colors.neutral300,
            style = AppTheme.typography.text_14
        )

        HSpacer(6)
    }
}