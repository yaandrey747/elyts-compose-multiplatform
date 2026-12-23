package elyts.ru.models

import androidx.compose.runtime.Immutable
import models.TabCategoryItem

@Immutable
internal sealed interface BrandsScreenEvent {
    data class TabItemClick(val tabCategoryItem: TabCategoryItem): BrandsScreenEvent
    data class SearchBrandChanged(val query: String): BrandsScreenEvent
    data object SearchIconClick: BrandsScreenEvent
    data class BrandClick(val brand: BrandUI): BrandsScreenEvent
    data class FavoriteClick(val brand: BrandUI): BrandsScreenEvent
    data object Refresh: BrandsScreenEvent
    data class UpdateBasketCount(val count: Int): BrandsScreenEvent
    data object CheckSelectedTabCategory: BrandsScreenEvent
}
