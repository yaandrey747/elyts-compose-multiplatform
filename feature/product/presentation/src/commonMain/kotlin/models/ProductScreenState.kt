package models

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import models.product.Product
import models.product.UiProductSize
import models.table_size.ProductTableSize
import models.ui.ProductScreenContentItem
import models.ui.UiProductDetail
import models.ui.UiTabProductInfoItem
import models.ui.productInfoTabsList

@Stable
data class ProductScreenState(
    val state: State = State.Loading,
    val productStatus: ProductStatus = ProductStatus.Default,

    val contentItems: List<ProductScreenContentItem> = emptyList(),

    val isLoading: Boolean = false,
    val error: Throwable? = null,
    val errorMessage: String? = null,
    val productId: String = "",
    val sectionId: String? = null,
    val recommendationBlockName: String? = null,
    val product: UiProductDetail = UiProductDetail.Empty,
    val productInfoTabs: List<UiTabProductInfoItem> = productInfoTabsList,
    val tableSize: ProductTableSize = ProductTableSize.Empty,
    val setList: List<Product> = emptyList(),
    val imageOnTheModel: List<Product> = emptyList(),
    val alternativesProducts: List<Product> = emptyList(),
    val relatedProducts: List<Product> = emptyList(),
    val watchRecentlyProducts: List<Product> = emptyList(),
    val isCopyCode: Boolean = false,
    val selectedSize: UiProductSize? = null,

    val email: String = "",

    val toBuyInOneClickActive: Boolean = false,

    val isShowedFullScreenImages: Boolean = false,
    val fullScreenImagePosition: Int = 0,

    val isShowSelectSizeDialog: Boolean = false,
    val isShowSuccessAddToBasketDialog: Boolean = false,
    val isShowSuccessSubscribeDialog: Boolean = false,
    val isShowSubscribeDialog: Boolean = false,
    val isShowSplitInfoDialog: Boolean = false,

    ) {
    val isEmptySizes: Boolean
        get() = product.sizes.isNullOrEmpty()

    @Immutable
    sealed interface State {
        data object Loading : State
        data object Default : State
        data class Error(val error: Throwable, val errorMessage: String) : State
    }

    @Immutable
    sealed interface ProductStatus {
        data object Default : ProductStatus
        data object ProductInBasket : ProductStatus
        data object NotAvailableToBuy : ProductStatus
        data object SubscribeProduct : ProductStatus
    }
}
