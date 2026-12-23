package components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import components.components.DotSize
import components.components.DotsView
import components.components.LoadingView
import components.components.VSpacer
import components.extensions.rippleClickable
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_Screen_what_to_where_with
import models.ProductScreenEvent
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun PhotoSliderView(
    items: List<String>,
    imageOnModel: Boolean,
    modifier: Modifier = Modifier,
    eventHandler: (ProductScreenEvent) -> Unit
) {
    val pagerSate = rememberPagerState { items.size }

    Box {
        Column(
            modifier = modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerSate,
                modifier = Modifier
                    .fillMaxWidth(),
                pageSize = PageSize.Fixed(228.dp),
                beyondViewportPageCount = PagerDefaults.BeyondViewportPageCount,
                snapPosition = SnapPosition.Start
            ) { index ->
                val item = items.getOrNull(index)

                if (item.isNullOrBlank()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(331.dp)
                    )
                } else {
                    SubcomposeAsyncImage(
                        model = item,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(331.dp)
                            .rippleClickable {
                                eventHandler(ProductScreenEvent.OpenFullImage(index))
                            },
                        loading = {
                            LoadingView(modifier = Modifier.fillMaxSize())
                        },
                        success = {
                            Image(
                                painter = painter,
                                contentDescription = null,
                                contentScale = ContentScale.FillWidth,
                                alignment = Alignment.Center,
                            )
                        },
                        error = {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(color = AppTheme.colors.neutral100)
                            )
                        }
                    )
                }
            }

            VSpacer(8)

            DotsView(
                dotSize = DotSize.Small,
                listSize = if (items.size >= 2) items.size - 1 else items.size,
                currentIndex = pagerSate.currentPage
            )
        }

        AnimatedVisibility(
            visible = pagerSate.currentPage > 0 && imageOnModel,
            modifier = Modifier.align(Alignment.BottomEnd),
            enter = slideInHorizontally { it / 2 } + fadeIn(),
            exit = slideOutHorizontally { it / 2 } + fadeOut()
        ) {
            WhatToWhereWithButton(
                modifier = Modifier.padding(bottom = 30.dp, end = 16.dp)
            ) {
                eventHandler(ProductScreenEvent.WhatToWhereWithBtnClick)
            }
        }
    }
}

@Composable
private fun WhatToWhereWithButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .width(120.dp)
            .height(32.dp)
            .background(color = AppTheme.colors.neutral)
            .border(1.dp, color = AppTheme.colors.neutral500)
            .rippleClickable(onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(Res.string.product_Screen_what_to_where_with),
            style = AppTheme.typography.button_xs
        )
    }
}

@Preview
@Composable
private fun PreviewButton() {
    AppTheme.initDefaultFont()

    WhatToWhereWithButton() {

    }
}

@Preview
@Composable
private fun Preview() {
    PhotoSliderView(
        items = listOf("", "", "", "", ""),
        imageOnModel = true,
    ) {

    }
}