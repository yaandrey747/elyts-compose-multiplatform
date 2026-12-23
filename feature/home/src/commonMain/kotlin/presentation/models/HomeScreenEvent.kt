package presentation.models

import domain.models.Banner
import models.TabCategoryItem
import models.ProductViewType
import models.product.Product

sealed interface HomeScreenEvent {
    data object SearchIconClick : HomeScreenEvent
    data object BasketIconClick : HomeScreenEvent
    data object CloseUpdateAppNoticeCLick : HomeScreenEvent
    data object UpdateAppClick : HomeScreenEvent
    data class ChangeTabClick(val tabCategoryItem: TabCategoryItem): HomeScreenEvent
    data class BannerClick(val banner: Banner) : HomeScreenEvent
    data class ProductClick(
        val product: Product,
        val productViewType: ProductViewType
    ) : HomeScreenEvent
    data class FavoriteProductClick(
        val product: Product,
        val isFavorite: Boolean,
        val productViewType: ProductViewType
    ) : HomeScreenEvent

    data object ViewCollectionClick : HomeScreenEvent
    data object RetryLoading: HomeScreenEvent
    data class UpdateProductViewFromType(
        val product: Product,
        val productViewType: ProductViewType?
    ): HomeScreenEvent
    data object RefreshScreen: HomeScreenEvent
    data class SetBadgeCount(val count: Int?): HomeScreenEvent
}