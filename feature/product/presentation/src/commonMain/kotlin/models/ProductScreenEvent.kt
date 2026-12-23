package models

import models.product.Product
import models.product.UiProductSize
import models.ui.UiBtnProduct
import models.ui.UiTabProductInfoItem

sealed interface ProductScreenEvent {
    data class LoadScreen(
        val productId: String,
        val sectionId: String?,
        val recommendationBlockName: String?
    ) : ProductScreenEvent

    data object OnBackClick : ProductScreenEvent
    data class OpenFullImage(val position: Int) : ProductScreenEvent

    data object WhatToWhereWithBtnClick : ProductScreenEvent
    data object ShareClick : ProductScreenEvent
    data object MainFavoriteClick : ProductScreenEvent

    data object BadgeClick : ProductScreenEvent
    data object CopyCodeClick : ProductScreenEvent
    data object SplitInfoClick : ProductScreenEvent
    data class OtherColorClick(val item: OtherColor) : ProductScreenEvent
    data object TableSizesClick : ProductScreenEvent
    data class SelectSizeClick(val size: UiProductSize) : ProductScreenEvent
    data class SelectSizeFromDialogClick(val size: UiProductSize) : ProductScreenEvent
    data object CityClick : ProductScreenEvent
    data object WhatsUpClick : ProductScreenEvent

    data object ReadDeliveryTermsClick : ProductScreenEvent
    data object ReadReturnTermsClick : ProductScreenEvent

    data class ComponentButtonClick(val item: UiBtnProduct) : ProductScreenEvent
    data class ProductInfoTabClick(val item: UiTabProductInfoItem) : ProductScreenEvent
    data object PrivacyPolicyClick : ProductScreenEvent

    data class ProductClick(
        val product: Product,
        val recommBlockType: ProductViewType,
    ) : ProductScreenEvent

    data class FavoriteClick(
        val product: Product,
        val recommBlockType: ProductViewType,
    ) : ProductScreenEvent

    data class EmailChanged(val text: String) : ProductScreenEvent
    data object SendEmailToNotice : ProductScreenEvent

    data object BuyInOneClick : ProductScreenEvent
    data object AddToBasketClick : ProductScreenEvent
    data object AddToBasketFromSelectSizeDialogClick : ProductScreenEvent

    data object SubscribeOnNotice : ProductScreenEvent
    data object CloseFullScreenImages : ProductScreenEvent
    data object NavigateToBasket : ProductScreenEvent

    data object DismissSelectSizeDialog : ProductScreenEvent
    data object DismissSuccessAddToBasketDialog : ProductScreenEvent
    data object DismissSuccessSubscribeDialog : ProductScreenEvent
    data object DismissSubscribeDialog : ProductScreenEvent
    data object DismissSplitInfoDialog : ProductScreenEvent
}