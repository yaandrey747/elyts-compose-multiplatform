package presentation

import components.base.BaseViewModel
import dataSotrages.CategoryDataStorage
import domain.interactors.HomeInteractor
import domain.models.Banner
import domain.models.BannerType
import models.TabCategoryItem
import presentation.models.HomeScreenAction
import presentation.models.HomeScreenEvent
import presentation.models.HomeScreenState
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import models.ProductViewType
import models.product.Product

internal class HomeScreenViewModel(
    private val homeInteractor: HomeInteractor,
//    private val favoriteUseCase: FavoriteUseCase,
//    private val favoriteUpdateUseCase: FavoriteUpdateUseCase,
    private val categoryDataStorage: CategoryDataStorage,
) : BaseViewModel<HomeScreenState, HomeScreenAction, HomeScreenEvent>(
    defaultState = HomeScreenState(
        basketItemsCount = 0,
        tabsItems = listOf(),
        mainBanner = Banner(
            id = "",
            brandId = null,
            cat = null,
            imageUrl = "",
            title = "",
            url = null,
            bannerType = BannerType.MAIN
        ),
        productsElytsStyle = listOf(),
        elytsStyleId = "",
        brandsBanners = listOf(),
        bottomBanners = listOf(),
        checkUpdateApp = null,
        isCloseUpdateApp = true
    ),
) {
    private var selectedCategoryId: String? = null

    init {
        launchViewModelScope {
            categoryDataStorage.categoryState.collectLatest {
                selectedCategoryId = it ?: return@collectLatest
                loadMain(selectedCategoryId ?: return@collectLatest)
            }
        }

        launchViewModelScope {
            loadTabCategories()
            checkUpdateApp()
        }

//        launchViewModelScope {
//            favoriteUpdateUseCase.productFavorite.collectLatest { product ->
//                if (favoriteFromThis) return@collectLatest
//                updateProductViewFromType(product, null)
//            }
//        }
    }

    override fun obtainEvent(viewEvent: HomeScreenEvent) {
        when (viewEvent) {
            is HomeScreenEvent.BannerClick -> {
                if (viewEvent.banner.url.isNullOrEmpty()) {
                    navigateToCatalogProduct(banner = viewEvent.banner)
                } else {
                    openLinkUrl(viewEvent.banner.url!!)
                }
            }

            HomeScreenEvent.BasketIconClick -> showBasketDialog()
            HomeScreenEvent.CloseUpdateAppNoticeCLick -> closeUpdateAppNotice()
            is HomeScreenEvent.FavoriteProductClick -> initFavorite(
                product = viewEvent.product,
                isFavorite = viewEvent.isFavorite,
                productViewType = viewEvent.productViewType
            )

            is HomeScreenEvent.ProductClick -> productClick(
                product = viewEvent.product,
                productViewType = viewEvent.productViewType
            )

            HomeScreenEvent.RetryLoading -> updateData()
            HomeScreenEvent.SearchIconClick -> navigateToGlobalSearch()
            HomeScreenEvent.UpdateAppClick -> updateApp()
            HomeScreenEvent.ViewCollectionClick -> viewCollection()
            is HomeScreenEvent.ChangeTabClick -> changeCategory(viewEvent.tabCategoryItem)
            is HomeScreenEvent.SetBadgeCount -> setBadgeBasketCountItems(viewEvent.count)
            is HomeScreenEvent.UpdateProductViewFromType -> updateProductViewFromType(
                viewEvent.product,
                viewEvent.productViewType
            )

            is HomeScreenEvent.RefreshScreen -> {
                updateState { copy(isRefreshing = true) }
                updateData()
            }
        }
    }

    private fun setBadgeBasketCountItems(count: Int?) {
        updateState { copy(basketItemsCount = count ?: 0) }
    }

    private fun viewCollection() {
//        navigateTo(
//            Screens.toCatalogProducts(
//                qualifier, CatalogItem(
//                    sectionId = viewState.elytsStyleId,
//                    title = "Новые поступления"
//                )
//            )
//        )
    }

    private fun updateApp() {
        viewAction = HomeScreenAction.OpenLinkUrl(viewState.checkUpdateApp?.linkApp.orEmpty())
    }

    private fun closeUpdateAppNotice() {
        updateState { copy(isCloseUpdateApp = true) }
    }

    private fun showBasketDialog() {
        viewAction = HomeScreenAction.ShowBasketDialog
    }

    private fun productClick(product: Product, productViewType: ProductViewType) {
        when (productViewType) {
            ProductViewType.PERSONAL_RECOMMENDATION -> navigateToProduct(
                product.id,
                Const.RecommendationBlock.HOME_PAGE
            )

            else -> navigateToProduct(product.id)
        }
    }

    private fun openLinkUrl(url: String) {
        viewAction = HomeScreenAction.OpenLinkUrl(url)

        viewState = viewState.copy(
            productsElytsStyle = viewState.productsElytsStyle.toMutableList().apply {
                firstOrNull { it.id == "123" }?.let { remove(it) }
            }
        )
    }

    private fun changeCategory(tabCategoryItem: TabCategoryItem) {
        launchViewModelScope {
            categoryDataStorage.saveCategoryId(tabCategoryItem.id)
        }

        updateState {
            copy(
                tabsItems = tabsItems.map {
                    it.copy(
                        selected = tabCategoryItem.id == it.id
                    )
                }
            )
        }
    }

    private fun updateData(categoryId: String? = null) = viewModelScope.launch {
        loadMainScreenDataFromCategory(categoryId ?: selectedCategoryId ?: return@launch)
    }

    private fun loadMainScreenDataFromCategory(categoryId: String) {
        loadMain(categoryId)
    }

    private fun loadMain(categoryId: String) {
        runMethod(
            method = { homeInteractor.getMain(categoryId) },
            onSuccess = { mainScreenData ->
                updateState {
                    copy(
                        isRefreshing = false,
                        mainBanner = mainScreenData.main.firstOrNull(),
                        productsElytsStyle = mainScreenData.elytsStyle,
                        elytsStyleId = mainScreenData.elytsStyleId,
                        brandsBanners = mainScreenData.newBrands,
                        bottomBanners = mainScreenData.secondary
                    )
                }
            },
            onLoading = {
                updateState { copy(isLoading = isLoading) }
            }
        )
    }

    private fun saveCategoryId(categoryId: String) = viewModelScope.launch {
        categoryDataStorage.saveCategoryId(categoryId)
    }

    private fun checkUpdateApp() = viewModelScope.launch {
        runMethod(
            method = { homeInteractor.checkUpdateApp() },
            onSuccess = { checkUpdateApp ->
                updateState {
                    copy(
                        checkUpdateApp = checkUpdateApp,
                        isCloseUpdateApp = false
                    )
                }
            },
            onLoading = {
                updateState { copy(isLoading = isLoading) }
            }
        )
    }

    private fun loadTabCategories() = viewModelScope.launch {
        runMethod(
            method = { homeInteractor.getTabCategoryItems() },
            onSuccess = { list ->
                if (selectedCategoryId.isNullOrBlank()) {
                    val id = list.first().id
                    saveCategoryId(id)
                    loadMainScreenDataFromCategory(id)
                }

                updateState {
                    copy(
                        tabsItems = list.map {
                            it.copy(
                                selected = it.id == selectedCategoryId
                            )
                        }
                    )
                }

                loadMainScreenDataFromCategory(selectedCategoryId ?: return@runMethod)
            },
            onLoading = {
                updateState { copy(isLoading = isLoading) }
            }
        )
    }

    private fun navigateToProduct(productId: String, recommendationsBlock: String? = null) {
        sendAction {
            HomeScreenAction.NavigateToProduct(
                productId = productId,
                sectionId = selectedCategoryId ?: return@sendAction null,
                recommendationBlock = recommendationsBlock
            )
        }
    }

    private fun navigateToGlobalSearch() {
        sendAction { HomeScreenAction.NavigateToGlobalSearch }
    }

    private fun navigateToCatalogProduct(banner: Banner) {
        val isBrand = !banner.brandId.isNullOrEmpty()
//
//        navigateTo(
//            Screens.toCatalogProducts(
//                qualifier, CatalogItem(
//                    sectionId =
//                        when (banner.bannerType) {
//                            BRANDS -> selectedCategoryId
//                            else -> banner.cat.orEmpty()
//                        },
//                    title = banner.title,
//                    brandId = banner.brandId.orEmpty(),
//                    catalogType = if (isBrand) {
//                        CatalogItem.CatalogType.BRAND
//                    } else {
//                        CatalogItem.CatalogType.SECTION
//                    }
//                )
//            )
//        )
    }

    private fun initFavorite(
        product: Product,
        isFavorite: Boolean,
        productViewType: ProductViewType
    ) {
        if (isFavorite) {
            deleteFromFavoriteProduct(product.copy(isFavorite = false), productViewType)
        } else {
            addToFavoriteProduct(product.copy(isFavorite = true), productViewType)
        }
    }


    private fun addToFavoriteProduct(product: Product, productViewType: ProductViewType) {
//        runMethod(
//            method = { favoriteUseCase.addToFavorite(product) },
//            onSuccess = {
//                if (it) {
//                    updateProductViewFromType(product, productViewType)
//                    viewModelScope.launch { favoriteUpdateUseCase.updateProduct(product) }
//                }
//            },
//            onLoading = {
//                updateState { copy(isLoading = isLoading) }
//            }
//        )
    }

    private fun deleteFromFavoriteProduct(product: Product, productViewType: ProductViewType) {
//        runFlow(
//            operation = favoriteUseCase.deleteFromFavorite(product),
//            onSuccess = {
//                if (it) {
//                    updateProductViewFromType(product, productViewType)
//                    viewModelScope.launch { favoriteUpdateUseCase.updateProduct(product) }
//                }
//            },
//            onLoading = {
//                updateState { copy(isLoading = isLoading) }
//            }
//        )
    }



    private fun updateProductViewFromType(product: Product, productViewType: ProductViewType?) {
        when (productViewType) {
//            ProductViewType.RECOMMENDATION -> updateProductViewStateFlow(
//                _productsElytsRecommendations,
//                product
//            )

            ProductViewType.LIFE_STYLE -> {
                updateState {
                    copy(
                        productsElytsStyle = viewState.productsElytsStyle.map { item ->
                            item.copy(
                                isFavorite = if (item.id == product.id) {
                                    product.isFavorite
                                } else {
                                    item.isFavorite
                                }
                            )
                        }
                    )
                }
            }

            ProductViewType.IMAGE_MODEL, ProductViewType.VIEWED_RECOMMENDED -> Unit
            else -> {
//                viewModelScope.launch {
//                    updateProductViewStateFlow(
//                        _productsElytsRecommendations,
//                        product
//                    )
//                    updateProductViewStateFlow(_productsElytsStyle, product)
//                }
            }
        }
    }
}