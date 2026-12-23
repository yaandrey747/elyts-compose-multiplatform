package elyts.ru.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_heart
import elyts.core.common.generated.resources.ic_heart_filled_s
import elyts.ru.models.BrandUI
import org.jetbrains.compose.resources.painterResource
import shared.AppTheme

@Composable
internal fun BrandBoxItem(
    item: BrandUI.BrandImage,
    modifier: Modifier = Modifier,
    onFavoriteClick: (BrandUI.BrandImage) -> Unit,
    onItemClick: (BrandUI.BrandImage) -> Unit
) {
    Box(
        modifier = modifier
            .aspectRatio(2.4f)
            .background(color = AppTheme.colors.neutral20)
            .rippleClickable { onItemClick(item) }
    ) {
        if (item.imageUrl.isNullOrBlank()) {
            Text(
                text = item.title,
                modifier = Modifier.align(Alignment.Center),
                style = AppTheme.typography.h6
            )
        } else {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.title,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 15.dp, horizontal = 34.dp),
                contentScale = ContentScale.FillHeight
            )
        }

        IconButton(
            onClick = { onFavoriteClick(item) },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(36.dp)
        ) {
            Image(
                modifier = Modifier.size(16.dp),
                painter = painterResource(
                    if (item.isFavorite) {
                        Res.drawable.ic_heart_filled_s
                    } else {
                        Res.drawable.ic_heart
                    }
                ),
                contentDescription = null
            )
        }
    }
}