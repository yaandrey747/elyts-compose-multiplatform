package presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.components.CategoryTabView
import components.components.CollectionView
import components.components.DotSize
import components.components.ToolbarWithLogo
import components.components.badge.ElytsBadge
import components.extensions.rippleClickable
import components.shared.horizontalPager.ElytsHorizontalPager
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_bag
import elyts.core.common.generated.resources.ic_search
import elyts.core.common.generated.resources.main_screen_title_new_collection
import models.ProductViewType
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import presentation.components.BannerHorizontalView
import presentation.components.BottomBannersView
import presentation.components.UpdateAppView
import presentation.models.HomeScreenEvent
import presentation.models.HomeScreenState
import shared.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeScreenContent(
    state: HomeScreenState,
    eventHandler: (HomeScreenEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        ToolbarWithLogo(
            modifier = Modifier.padding(end = AppTheme.dimensions.value10.dp)
        ) {
            IconButton(
                modifier = Modifier
                    .offset(x = 0.5.dp, y = (-0.2).dp),
                onClick = { eventHandler(HomeScreenEvent.SearchIconClick) }
            ) {
                Icon(
                    painter = painterResource(resource = Res.drawable.ic_search),
                    contentDescription = null
                )
            }

            ElytsBadge(state.basketItemsCount) {
                IconButton(onClick = { eventHandler(HomeScreenEvent.BasketIconClick) }) {
                    Icon(
                        painter = painterResource(resource = Res.drawable.ic_bag),
                        contentDescription = null
                    )
                }
            }
        }

        if (state.tabsItems.isNotEmpty()) {
            CategoryTabView(tabs = state.tabsItems) {
                eventHandler(HomeScreenEvent.ChangeTabClick(it))
            }
        }

        val lazyListState = rememberLazyListState()

        PullToRefreshBox(
            isRefreshing = state.isRefreshing,
            modifier = Modifier
                .fillMaxSize(),
            onRefresh = { eventHandler(HomeScreenEvent.RefreshScreen) }
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                state = lazyListState,
                contentPadding = PaddingValues(
                    top = AppTheme.dimensions.value16.dp,
                    bottom = AppTheme.dimensions.value24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(AppTheme.dimensions.value48.dp)
            ) {
                if (!state.isCloseUpdateApp && state.checkUpdateApp != null) {
                    item {
                        UpdateAppView(onClose = { eventHandler(HomeScreenEvent.CloseUpdateAppNoticeCLick) }) {
                            eventHandler(HomeScreenEvent.UpdateAppClick)
                        }
                    }
                }

                if (!state.mainBanner?.imageUrl.isNullOrBlank()) {
                    item {
                        AsyncImage(
                            model = state.mainBanner?.imageUrl,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.78f)
                                .rippleClickable {
                                    eventHandler(HomeScreenEvent.BannerClick(state.mainBanner!!))
                                },
                        )
                    }
                }

                if (state.productsElytsStyle.isNotEmpty()) {
                    item {
                        CollectionView(
                            title = stringResource(Res.string.main_screen_title_new_collection),
                            products = state.productsElytsStyle.chunked(2),
                            dotSize = DotSize.Small,
                            onProductClick = {
                                eventHandler(
                                    HomeScreenEvent.ProductClick(
                                        product = it,
                                        productViewType = ProductViewType.LIFE_STYLE
                                    )
                                )
                            },
                            onFavoriteProductClick = {
                                eventHandler(
                                    HomeScreenEvent.FavoriteProductClick(
                                        product = it,
                                        isFavorite = it.isFavorite,
                                        productViewType = ProductViewType.LIFE_STYLE
                                    )
                                )
                            },
                            onViewCollectionClick = {
                                eventHandler(HomeScreenEvent.ViewCollectionClick)
                            }
                        )
                    }
                }

                if (state.brandsBanners.isNotEmpty()) {
                    item {
                        BannerHorizontalView(
                            banners = state.brandsBanners,
                        ) {
                            eventHandler(HomeScreenEvent.BannerClick(it))
                        }
                    }
                }

                if (state.bottomBanners.isNotEmpty()) {
                    item {
                        BottomBannersView(
                            modifier = Modifier.padding(horizontal = AppTheme.dimensions.value16.dp),
                            list = state.bottomBanners,
                        ) {
                            eventHandler(it)
                        }
                    }
                }
            }
        }
    }
}