package presentation.models

import androidx.compose.runtime.Stable
import domain.models.Banner
import domain.models.CheckUpdateApp
import models.TabCategoryItem
import models.product.Product

@Stable
data class HomeScreenState(
    val isRefreshing: Boolean = false,
    val isLoading: Boolean = true,
    val basketItemsCount: Int = 0,
    val tabsItems: List<TabCategoryItem>,
    val mainBanner: Banner?,
    val productsElytsStyle: List<Product>,
    val elytsStyleId: String,
    val brandsBanners: List<Banner>,
    val bottomBanners: List<Banner>,
    val checkUpdateApp: CheckUpdateApp?,
    val isCloseUpdateApp: Boolean,
)
