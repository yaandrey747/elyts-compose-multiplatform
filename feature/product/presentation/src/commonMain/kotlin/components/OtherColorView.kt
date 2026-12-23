package components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.extensions.modifyIf
import components.extensions.rippleClickable
import models.OtherColor
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.test_image_banner
import elyts.feature.product.presentation.generated.resources.Res as ResCommon
import elyts.feature.product.presentation.generated.resources.color
import components.components.HSpacer
import components.components.VSpacer
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@Composable
internal fun OtherColorView(
    modifier: Modifier = Modifier,
    color: String,
    items: List<OtherColor>,
    onItemClick: (item: OtherColor) -> Unit,
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = stringResource(ResCommon.string.color),
                color = AppTheme.colors.neutral300,
                style = AppTheme.typography.text_14
            )

            HSpacer(4)

            Text(
                text = color,
                color = AppTheme.colors.neutral500,
                style = AppTheme.typography.h6
            )
        }

        VSpacer(12)

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items) { item ->
                ItemView(item = item, onItemClick = onItemClick)
            }
        }
    }
}

@Composable
private fun ItemView(
    item: OtherColor,
    onItemClick: (item: OtherColor) -> Unit,
) {
    val colors = AppTheme.colors

    AsyncImage(
        model = item.imageUrl,
        contentDescription = null,
        modifier = Modifier
            .size(64.dp, 93.dp)
            .modifyIf(item.selected) {
                then(
                    Modifier.border(
                        width = 1.dp,
                        color = colors.primary500
                    )
                )
            }
            .rippleClickable { onItemClick(item) },
        placeholder = painterResource(Res.drawable.test_image_banner), // TODO FIXME
        contentScale = ContentScale.FillHeight,
    )
}