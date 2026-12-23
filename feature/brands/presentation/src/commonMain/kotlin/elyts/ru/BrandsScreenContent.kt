package elyts.ru

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import components.components.CategoryTabView
import components.components.ElytsToolbar
import components.components.LoadingView
import components.components.RefreshIndicator
import components.components.badge.ElytsBadge
import components.components.buttons.ElytsFilledButton
import components.components.textFields.SearchTextField
import components.extensions.clearFocusFromTap
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.brand_screen_search_hint
import elyts.core.common.generated.resources.brands_screen_all_brands_alphabet
import elyts.core.common.generated.resources.brands_screen_search_empty_first
import elyts.core.common.generated.resources.brands_screen_search_empty_second
import elyts.core.common.generated.resources.ic_arrow_down
import elyts.core.common.generated.resources.ic_search
import elyts.ru.components.BrandBoxItem
import elyts.ru.components.BrandItemView
import elyts.ru.components.BrandLetterItemView
import elyts.ru.components.BrandsItemTitleView
import components.components.VSpacer
import elyts.ru.models.BrandUI
import elyts.ru.models.BrandsScreenEvent
import elyts.ru.models.BrandsScreenState
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme
import shared.Device
import shared.LocalDeviceProvider
import kotlin.math.abs

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun BrandsScreenContent(
    state: BrandsScreenState,
    eventHandler: (BrandsScreenEvent) -> Unit
) {
    val focusManager = LocalFocusManager.current
//    val lazyGridState = rememberLazyGridState()
    val refreshState = rememberPullToRefreshState()
    val device = LocalDeviceProvider.current
    val isTablet = device == Device.Tablet

    LaunchedEffect(Unit) {
        state.lazyGridState.interactionSource.interactions.collect {
            if (it is DragInteraction) {
                focusManager.clearFocus()
            }
        }
    }

    LaunchedEffect(state.searchQuery) {
        if (state.searchQuery.isBlank()) return@LaunchedEffect
        if (state.lazyGridState.firstVisibleItemIndex == 0) return@LaunchedEffect
        state.lazyGridState.scrollToItem(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .clearFocusFromTap()
    ) {
        ElytsToolbar(
            title = "Бренды", //stringResource(Res.string.brands_screen_toolbar_title),
            modifier = Modifier.padding(end = 10.dp),
            rightIcons = {
                ElytsBadge(state.basketItemCount) {
                    IconButton(onClick = { eventHandler(BrandsScreenEvent.SearchIconClick) }) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_search),
                            contentDescription = null
                        )
                    }
                }
            }
        )

        VSpacer(20)

        SearchTextField(
            text = state.searchQuery,
            hint = stringResource(Res.string.brand_screen_search_hint),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            eventHandler(BrandsScreenEvent.SearchBrandChanged(it))
        }

        VSpacer(16)

        CategoryTabView(state.tabs) {
            eventHandler(BrandsScreenEvent.TabItemClick(it))
        }

        AnimatedContent(
            targetState = state.state, label = "",
            transitionSpec = {
                fadeIn(animationSpec = tween(500)) togetherWith fadeOut(animationSpec = tween(500))
            }
        ) { targetState ->
            when (targetState) {
                BrandsScreenState.State.Preload -> Box(modifier = Modifier.fillMaxSize()) {
                    LoadingView(isLoading = true, modifier = Modifier.size(48.dp))
                }

                BrandsScreenState.State.Default -> {
                    PullToRefreshBox(
                        isRefreshing = state.isLoading,
                        state = refreshState,
                         onRefresh = { eventHandler(BrandsScreenEvent.Refresh) },
                        indicator = {
                            RefreshIndicator(
                                state = refreshState,
                                isRefreshing = state.isLoading,
                                modifier = Modifier.align(Alignment.TopCenter)
                            )
                        },
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        BrandsGrid(
                            isTablet = isTablet,
                            lazyGridState = state.lazyGridState
                        ) {
                            brandsContent(
                                data = state.data,
                                isTablet = isTablet,
                                eventHandler = eventHandler
                            )
                        }

                        VerticalScrollableAlphabet(
                            alphabet = state.alphabet,
                            data = state.data,
                            lazyGridState = state.lazyGridState
                        )

                        AlphabetButton(
                            data = state.data,
                            gridState = state.lazyGridState
                        )
                    }
                }

                BrandsScreenState.State.Search -> {
                    Box(modifier = Modifier.fillMaxSize()) {
                        BrandsGrid(isTablet = isTablet, lazyGridState = state.lazyGridState) {
                            brandsContent(
                                data = state.data,
                                isTablet = isTablet,
                                eventHandler = eventHandler
                            )
                        }

                        LoadingView(isLoading = state.isLoading, modifier = Modifier.size(48.dp))
                    }
                }

                BrandsScreenState.State.EmptySearch -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = buildAnnotatedString {
                                append(stringResource(Res.string.brands_screen_search_empty_first))
                                withStyle(
                                    SpanStyle(
                                        fontWeight = FontWeight.Medium
                                    )
                                ) {
                                    append(" «${state.searchQuery}» ")
                                }
                                append(stringResource(Res.string.brands_screen_search_empty_second))
                            },
                            textAlign = TextAlign.Center,
                            style = AppTheme.typography.text_14
                        )
                    }
                }
            }
        }
    }
}

enum class BrandContentType {
    Letter, Title, BrandImage, BrandItem
}

@Composable
private fun BoxScope.AlphabetButton(
    data: List<BrandUI>,
    gridState: LazyGridState
) {
    val scope = rememberCoroutineScope()
    val isVisibleButton by remember {
        derivedStateOf {
            val item = gridState.layoutInfo.visibleItemsInfo.firstOrNull {
                it.contentType == BrandContentType.Letter ||
                        it.contentType == BrandContentType.BrandItem
            }
            item == null
        }
    }

    AnimatedVisibility(
        modifier = Modifier
            .align(Alignment.BottomCenter),
        enter = slideInVertically(
            initialOffsetY = {
                it / 2
            }
        ) + fadeIn(),
        exit = slideOutVertically(
            targetOffsetY = {
                it / 2
            }
        ) + fadeOut(),
        visible = isVisibleButton
    ) {
        ElytsFilledButton(
            text = stringResource(Res.string.brands_screen_all_brands_alphabet),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            endIcon = {
                Icon(
                    painter = painterResource(Res.drawable.ic_arrow_down),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = it
                )
            }
        ) {
            scope.launch {
                val index = data.indexOfFirst { it is BrandUI.Letter }
                gridState.animateScrollToItem(index)
            }
        }
    }
}

private fun LazyGridScope.brandsContent(
    data: List<BrandUI>,
    isTablet: Boolean,
    eventHandler: (BrandsScreenEvent) -> Unit
) {
    items(
        items = data,
        span = {
            when (it) {
                is BrandUI.BrandItem,
                is BrandUI.Letter,
                is BrandUI.Title -> GridItemSpan(maxLineSpan)

                is BrandUI.BrandImage -> GridItemSpan(
                    if (isTablet) {
                        2
                    } else {
                        1
                    }
                )
            }
        },
        contentType = {
            when (it) {
                is BrandUI.BrandImage -> BrandContentType.BrandImage
                is BrandUI.BrandItem -> BrandContentType.BrandItem
                is BrandUI.Letter -> BrandContentType.Letter
                is BrandUI.Title -> BrandContentType.Title
            }
        },
    ) { element ->
        when (element) {
            is BrandUI.Title -> BrandsItemTitleView(
                title = stringResource(element.textRes),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            is BrandUI.Letter -> {
                BrandLetterItemView(text = element.name)
            }

            is BrandUI.BrandImage -> BrandBoxItem(
                item = element,
                onFavoriteClick = {
                    eventHandler(BrandsScreenEvent.FavoriteClick(element))
                },
                onItemClick = {
                    eventHandler(BrandsScreenEvent.BrandClick(element))
                }
            )

            is BrandUI.BrandItem -> {
                BrandItemView(
                    item = element,
                    modifier = Modifier
                        .fillMaxWidth(),
                    onItemClickFavorite = {
                        eventHandler(BrandsScreenEvent.FavoriteClick(it))
                    },
                    onItemClick = { eventHandler(BrandsScreenEvent.BrandClick(it)) }
                )
            }
        }
    }
}

@Composable
internal fun BrandsGrid(
    isTablet: Boolean,
    lazyGridState: LazyGridState,
    content: LazyGridScope.() -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(
            if (isTablet) {
                4
            } else {
                2
            }
        ),
        state = lazyGridState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 32.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        content = content
    )
}

@Composable
private fun BoxScope.VerticalScrollableAlphabet(
    alphabet: List<String>,
    data: List<BrandUI>,
    lazyGridState: LazyGridState
) {
    val offsets = remember { mutableStateMapOf<Int, Float>() }
    var selectedHeaderIndex by remember { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()

    fun updateSelectedIndexIfNeeded(offset: Float) {
        val index = offsets
            .mapValues { abs(it.value - offset) }
            .entries
            .minByOrNull { it.value }
            ?.key ?: return
        if (selectedHeaderIndex == index) return

        selectedHeaderIndex = index
        val selectedItemIndex =
            data.indexOfFirst { (it as? BrandUI.Letter)?.name?.uppercase() == alphabet[selectedHeaderIndex] }

        scope.launch {
            lazyGridState.requestScrollToItem(selectedItemIndex)
        }
    }

    Column(
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .fillMaxHeight()
            .width(16.dp)
            .pointerInput(Unit) {
                detectTapGestures {
                    updateSelectedIndexIfNeeded(it.y)
                }
            }
            .pointerInput(Unit) {
                detectVerticalDragGestures { change, _ ->
                    updateSelectedIndexIfNeeded(change.position.y)
                }
            },
        verticalArrangement = Arrangement.spacedBy(1.dp, Alignment.CenterVertically)
    ) {
        val textColor = AppTheme.colors.primary500
        val style = AppTheme.typography.button_xs
        Spacer(Modifier.weight(1f))

        alphabet.forEachIndexed { index, text ->
            Text(
                text = text,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .onGloballyPositioned {
                        offsets[index] = it.boundsInParent().center.y
                    },
                textAlign = TextAlign.Center,
                color = textColor,
                style = style,
            )
        }

        Spacer(Modifier.weight(1.7f))
    }
}