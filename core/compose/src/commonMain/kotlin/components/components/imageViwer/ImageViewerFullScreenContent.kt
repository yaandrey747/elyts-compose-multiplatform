package components.components.imageViwer

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.splineBasedDecay
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.components.ScreenContainer
import components.imageViewer.dpToPx
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_arrow_back
import elyts.core.common.generated.resources.ic_arrow_next
import elyts.core.common.generated.resources.ic_close
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import shared.AppTheme
import shared.LocalBottomNavVisibility
import shared.LocalScreenSize

enum class DragValue { Top, Center, Bottom }

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ImageViewerFullScreenContent(
    currentPosition: Int,
    images: List<String>,
    onCloseClick: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val screenSize = LocalScreenSize.current

    val anchors = DraggableAnchors {
        DragValue.Top at -(screenSize.value.height / 2).dp.dpToPx(density)
        DragValue.Center at 0f
        DragValue.Bottom at (screenSize.value.height / 2).dp.dpToPx(density)
    }

    val anchorState = remember {
        AnchoredDraggableState(
            initialValue = DragValue.Center,
            anchors = anchors,
            positionalThreshold = { distance: Float -> distance * 0.6f },
            velocityThreshold = { with(density) { 125.dp.toPx() } },
            snapAnimationSpec = tween(),
            decayAnimationSpec = splineBasedDecay(density)
        )
    }

    val visibleBottomNavigation = LocalBottomNavVisibility.current

    DisposableEffect(Unit) {
        visibleBottomNavigation.value = false

        onDispose {
            visibleBottomNavigation.value = true
        }
    }

    LaunchedEffect(Unit) {
        snapshotFlow { anchorState.currentValue }.collect { state ->
            when (state) {
                DragValue.Top -> onCloseClick()
                DragValue.Center -> {}
                DragValue.Bottom -> onCloseClick()
            }
        }
    }

    val alphaAnimated by animateFloatAsState(
        targetValue = if (anchorState.requireOffset().toInt() != 0) 0f else 1f
    )

    ScreenContainer {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
        ) {
            val pagerState = rememberPagerState { images.size }

            val isEnabledPreviousButton = remember {
                derivedStateOf { pagerState.currentPage != 0 }
            }

            val isEnabledNextButton = remember {
                derivedStateOf { pagerState.currentPage != pagerState.pageCount }
            }

            LaunchedEffect(Unit) {
                pagerState.scrollToPage(currentPosition)
            }

            var isZoomed by remember { mutableStateOf(false) }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize(),
                beyondViewportPageCount = pagerState.pageCount,
                userScrollEnabled = !isZoomed
            ) { index ->
                val item = images[index]

                AsyncImage(
                    model = item,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .offset { IntOffset(x = 0, y = anchorState.requireOffset().toInt()) }
                        .anchoredDraggable(
                            state = anchorState,
                            orientation = Orientation.Vertical
                        )
                        .zoomableImage(anchorState) {
                            isZoomed = it
                        },
                    filterQuality = FilterQuality.High
                )
            }

            IconButton(
                onClick = onCloseClick,
                modifier = Modifier
                    .padding(AppTheme.dimensions.value16.dp)
                    .align(Alignment.TopStart)
                    .graphicsLayer {
                        alpha = alphaAnimated
                    }
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_close),
                    contentDescription = null
                )
            }

            Row(
                modifier = Modifier
                    .graphicsLayer {
                        alpha = alphaAnimated
                    }
                    .padding(bottom = AppTheme.dimensions.value48.dp)
                    .align(Alignment.BottomCenter),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconButton(
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    },
                    enabled = isEnabledPreviousButton.value
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_arrow_back),
                        contentDescription = null,
                        tint = if (isEnabledNextButton.value) {
                            AppTheme.colors.neutral500
                        } else {
                            AppTheme.colors.neutral300
                        }
                    )
                }

                Text(
                    text = buildString {
                        append(pagerState.currentPage + 1)
                        append(" / ")
                        append(pagerState.pageCount)
                    },
                    color = AppTheme.colors.neutral500,
                    style = AppTheme.typography.text_12
                )

                IconButton(
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    },
                    enabled = isEnabledNextButton.value
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_arrow_next),
                        contentDescription = null,
                        tint = if (isEnabledNextButton.value) {
                            AppTheme.colors.neutral500
                        } else {
                            AppTheme.colors.neutral100
                        }
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun Modifier.zoomableImage(
    anchoredDraggableState: AnchoredDraggableState<DragValue>,
    onZoomChanged: (Boolean) -> Unit
): Modifier = composed {
    var scale by remember { mutableStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    val isZoomed = scale > 1f

    LaunchedEffect(isZoomed) {
        onZoomChanged(isZoomed)
    }

    this
        .offset { IntOffset(x = 0, y = anchoredDraggableState.requireOffset().toInt()) }
        .let { modifier ->
            if (!isZoomed) {
                modifier.anchoredDraggable(
                    state = anchoredDraggableState,
                    orientation = Orientation.Vertical
                )
            } else modifier
        }
        .pointerInput(Unit) {
            detectTransformGestures { centroid, pan, zoom, _ ->
                val newScale = (scale * zoom).coerceIn(1f, 3f)
                offset = if (newScale == 1f) {
                    Offset.Zero
                } else {
                    (offset + pan).let {
                        Offset(
                            x = it.x.coerceIn(
                                -size.width * (newScale - 1f),
                                size.width * (newScale - 1f)
                            ),
                            y = it.y.coerceIn(
                                -size.height * (newScale - 1f),
                                size.height * (newScale - 1f)
                            )
                        )
                    }
                }
                scale = newScale
            }
        }
        .pointerInput(Unit) {
            detectTapGestures(
                onDoubleTap = {
                    scale = if (scale > 1f) 1f else 2f
                    offset = Offset.Zero
                }
            )
        }
        .graphicsLayer(
            scaleX = scale,
            scaleY = scale,
            translationX = offset.x,
            translationY = offset.y
        )
}