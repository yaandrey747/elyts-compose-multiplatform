package models

sealed interface ProductScreenAction {
    data object OnBack: ProductScreenAction
    data class ShowFullImageViewer(
        val currentPosition: Int,
        val images: List<String>,
    ) : ProductScreenAction

    data class OpenWebView(val url: String) : ProductScreenAction
    data class HandleLink(val url: String): ProductScreenAction
    data object NavigateToBasket: ProductScreenAction
    data object ScrollToImageOnModel: ProductScreenAction
}