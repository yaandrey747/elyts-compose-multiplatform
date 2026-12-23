package components.productInfoView

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import components.components.toDp
import components.extensions.rippleClickable
import models.ui.UiTabProductInfoItem
import models.ui.productInfoTabsList
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun ProductInfoTabView(
    tabs: List<UiTabProductInfoItem>,
    onClickTab: (UiTabProductInfoItem) -> Unit
) {
    val tabIndex = tabs.indexOfFirst { it.selected }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(41.dp)
    ) {
        Spacer(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .height(1.dp)
                .background(color = AppTheme.colors.primary50)
        )

        ProductInfoCustomTab(
            modifier = Modifier.fillMaxWidth(),
            selectedItemIndex = tabIndex,
            items = tabs
        ) {
            onClickTab(it)
        }
    }
}

@Composable
private fun MyTabIndicator(
    indicatorWidth: Dp,
    indicatorOffset: Dp,
    indicatorColor: Color,
) {
    Box(
        modifier = Modifier
            .height(1.dp)
            .width(width = indicatorWidth)
            .offset(x = indicatorOffset)
            .background(color = indicatorColor)
    )
}

@Composable
private fun MyTabItem(
    tabCategoryItem: UiTabProductInfoItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onWidthChange: (Dp) -> Unit,
    onOffset: (Offset) -> Unit
) {
    val density = LocalDensity.current

    Box(
        modifier = Modifier
            .rippleClickable(onClick)
            .fillMaxHeight()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = modifier
                .wrapContentWidth()
                .onGloballyPositioned { coordinates ->
                    onWidthChange(coordinates.size.width.toDp(density.density))
                    onOffset(
                        Offset(
                            coordinates.positionInRoot().x
                                .toInt()
                                .toDp(density.density).value, 0f
                        )
                    )
                },
            text = stringResource(tabCategoryItem.titleResId),
            color = if (tabCategoryItem.selected) {
                AppTheme.colors.primary500
            } else {
                AppTheme.colors.neutral500
            },
            textAlign = TextAlign.Center,
            style = AppTheme.typography.text_14
        )
    }
}

@Composable
internal fun ProductInfoCustomTab(
    modifier: Modifier,
    selectedItemIndex: Int,
    items: List<UiTabProductInfoItem>,
    onClick: (UiTabProductInfoItem) -> Unit,
) {
    if (items.isEmpty()) return
    val tabWidths = remember { mutableStateListOf(*Array(items.size) { 0.dp }) }
    val tabOffsets = remember { mutableStateListOf(*Array(items.size) { 0.dp }) }

    val animateIndicator = remember { mutableStateOf(false) }

    val animatedIndicatorOffset: Dp by animateDpAsState(
        targetValue = tabOffsets[selectedItemIndex],
        animationSpec = if (animateIndicator.value) tween(easing = LinearEasing) else snap(),
        label = "",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(41.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            items.mapIndexed { index, tabItem ->
                MyTabItem(
                    tabCategoryItem = tabItem,
                    onClick = {
                        animateIndicator.value = true
                        onClick(tabItem)
                    },
                    onWidthChange = { width ->
                        tabWidths[index] = width
                    },
                    onOffset = {
                        tabOffsets[index] = it.x.dp
                    }
                )
            }
        }

        MyTabIndicator(
            indicatorWidth = tabWidths[selectedItemIndex],
            indicatorOffset = animatedIndicatorOffset,
            indicatorColor = AppTheme.colors.primary500,
        )
    }
}

@Preview
@Composable
private fun TabsPreview() {
    Box(modifier = Modifier.fillMaxSize()) {
        ProductInfoTabView(
            tabs = productInfoTabsList
        ) {

        }
    }
}