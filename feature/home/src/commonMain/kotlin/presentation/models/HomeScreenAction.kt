package presentation.models

sealed interface HomeScreenAction {
    data class OpenLinkUrl(val url: String) : HomeScreenAction
    data object ShowBasketDialog : HomeScreenAction
    data object NavigateToGlobalSearch : HomeScreenAction
    data class NavigateToCatalog(val sectionId: String, val title: String) : HomeScreenAction
    data class NavigateToProduct(
        val productId: String,
        val sectionId: String,
        val recommendationBlock: String?
    ) : HomeScreenAction
}