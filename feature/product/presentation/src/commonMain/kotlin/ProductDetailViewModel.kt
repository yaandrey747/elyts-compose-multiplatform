import components.base.BaseViewModel
import interactor.ProductDetailScreenInteractor
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import models.ProductScreenAction
import models.ProductScreenEvent
import models.ProductScreenState
import models.ProductViewType
import models.product.Product
import models.product.UiProductSize
import models.ui.ProductScreenContentItem
import models.ui.UiBtnProduct
import models.ui.UiProductDetail
import models.ui.UiTabProductInfoItem
import utils.isZeroOrNull


internal class ProductDetailViewModel(
//    private val mainBoxId: Long,
    private val productDetailScreenInteractor: ProductDetailScreenInteractor,
//    private val favoriteUpdateUseCase: FavoriteUpdateUseCase,
//    private val basketUseCase: BasketUseCase,
//    private val analytics: Analytics,
) : BaseViewModel<ProductScreenState, ProductScreenAction, ProductScreenEvent>(
    defaultState = ProductScreenState(),
) {

    init {
//        viewModelScope.launch {
//            favoriteUpdateUseCase.productFavorite.collectLatest {
//                updateProductFavorites(it)
//            }
//        }

//        viewModelScope.launch {
//            basketUseCase.basketListProductAndSizes.collect { list ->
//                if (list.isEmpty()) return@collect
//
//                updateState { copy(productStatus = handleProductStatus(list)) }
//            }
//        }
    }

    override fun obtainEvent(viewEvent: ProductScreenEvent) {
        when (viewEvent) {
            is ProductScreenEvent.LoadScreen -> {
                if (viewState.product != UiProductDetail.Empty) return
                loadDetail(
                    productId = viewEvent.productId,
                    recommendationBlockName = viewEvent.recommendationBlockName
                )
            }

            ProductScreenEvent.OnBackClick -> onBackPressed(ProductScreenAction.OnBack)
            ProductScreenEvent.AddToBasketClick -> handleAddToBasketClick()
            ProductScreenEvent.BadgeClick -> handleBadgeClick()
            ProductScreenEvent.BuyInOneClick -> handleBuyToOneClick()
            ProductScreenEvent.CityClick -> {
                // TODO FIXME
            }

            is ProductScreenEvent.ComponentButtonClick -> navigateToCatalogFromComponentButton(
                btnProduct = viewEvent.item
            )

            ProductScreenEvent.CopyCodeClick -> copyCode()
            is ProductScreenEvent.FavoriteClick -> initFavorite(product = viewEvent.product)
            ProductScreenEvent.MainFavoriteClick -> initFavorite(product = viewState.product.generateProduct())
            is ProductScreenEvent.OpenFullImage -> {
                openFullScreenImage(position = viewEvent.position)
            }

            is ProductScreenEvent.OtherColorClick -> {
                if (viewEvent.item.id == viewState.productId) return
                navigateToProduct(
                    productId = viewEvent.item.id,
                    recommendationBlockType = null
                )
            }

            is ProductScreenEvent.ProductClick -> navigateToProduct(
                productId = viewEvent.product.id,
                recommendationBlockType = viewEvent.recommBlockType
            )

            is ProductScreenEvent.ProductInfoTabClick -> {
                infoTabChanged(item = viewEvent.item)
            }

            is ProductScreenEvent.ShareClick -> {
                productDetailScreenInteractor.shareProduct(
                    productDetail = viewState.product
                )
            }

            is ProductScreenEvent.SelectSizeClick -> selectSizeClick(size = viewEvent.size)
            is ProductScreenEvent.SelectSizeFromDialogClick -> selectSizeClick(size = viewEvent.size)

            ProductScreenEvent.SplitInfoClick -> {
                updateState { copy(isShowSplitInfoDialog = true) }
            }

            ProductScreenEvent.SubscribeOnNotice -> {
                updateState { copy(isShowSubscribeDialog = true) }
            }

            ProductScreenEvent.TableSizesClick -> navigateToTableSizesScreen()
            ProductScreenEvent.WhatsUpClick -> {
                handleLink(url = viewState.product.linkToWhatsapp)
            }

            ProductScreenEvent.CloseFullScreenImages -> {
                updateState { copy(isShowedFullScreenImages = false) }
            }

            ProductScreenEvent.AddToBasketFromSelectSizeDialogClick -> {
                updateState { copy(isShowSelectSizeDialog = false) }
                addToBasket()
            }

            ProductScreenEvent.DismissSelectSizeDialog -> {
                updateState { copy(isShowSelectSizeDialog = false) }
            }

            ProductScreenEvent.DismissSplitInfoDialog -> {
                updateState { copy(isShowSplitInfoDialog = false) }
            }

            ProductScreenEvent.DismissSubscribeDialog -> {
                updateState { copy(isShowSubscribeDialog = false) }
            }

            ProductScreenEvent.DismissSuccessAddToBasketDialog -> {
                updateState { copy(isShowSuccessAddToBasketDialog = false) }
            }

            ProductScreenEvent.DismissSuccessSubscribeDialog -> {
                updateState { copy(isShowSuccessSubscribeDialog = false) }
            }

            is ProductScreenEvent.EmailChanged -> handleEmailChanged(text = viewEvent.text)
            ProductScreenEvent.PrivacyPolicyClick -> loadPage(pageType = PageType.CONFIDENTIALITY)
            ProductScreenEvent.SendEmailToNotice -> {
                updateState { copy(isShowSubscribeDialog = false) }

                sendEmailToNotice()
            }

            ProductScreenEvent.ReadDeliveryTermsClick -> loadPage(pageType = PageType.DELIVERY)
            ProductScreenEvent.ReadReturnTermsClick -> loadPage(pageType = PageType.VOZVRAT)
            ProductScreenEvent.NavigateToBasket -> {
                updateState {
                    copy(
                        isShowSelectSizeDialog = false,
                        isShowSuccessAddToBasketDialog = false
                    )
                }
                navigateToBasket()
            }

            ProductScreenEvent.WhatToWhereWithBtnClick -> {
                sendAction { ProductScreenAction.ScrollToImageOnModel }
            }
        }
    }

    private fun handleProductStatus(
//        listIds: List<BasketProductIds> = basketUseCase.basketListProductAndSizes.value,
        product: UiProductDetail = viewState.product,
        size: UiProductSize? = viewState.selectedSize,
    ): ProductScreenState.ProductStatus {
//        fun checkProductIdInBasket(list: List<BasketProductIds>): Boolean {
//            return list.any { it.productId == product.id }
//        }

//        fun checkProductSizeInBasket(list: List<BasketProductIds>): Boolean {
//            return size?.id?.let { id -> list.any { it.sizeId == id } } ?: return false
//        }

        return if (product.sizes.isNullOrEmpty()) {
            when {
//                checkProductIdInBasket(listIds) -> {
//                    ProductScreenState.ProductStatus.ProductInBasket
//                }

                product.subscribe -> ProductScreenState.ProductStatus.SubscribeProduct

                !product.isAvailableToBuy -> ProductScreenState.ProductStatus.NotAvailableToBuy

                else -> ProductScreenState.ProductStatus.Default
            }
        } else {
            when {
//                checkProductSizeInBasket(listIds) -> {
//                    ProductScreenState.ProductStatus.ProductInBasket
//                }

                size?.subscribe == true -> ProductScreenState.ProductStatus.SubscribeProduct

                product.isAvailableToBuy &&
                        !product.sizes.isNullOrEmpty() -> ProductScreenState.ProductStatus.Default

                !product.isAvailableToBuy
                        && size?.subscribe == true -> ProductScreenState.ProductStatus.SubscribeProduct

                !product.isAvailableToBuy -> ProductScreenState.ProductStatus.NotAvailableToBuy

                else -> ProductScreenState.ProductStatus.Default
            }
        }
    }

    private fun loadPage(pageType: PageType) {
        viewModelScope.launch {
            runMethod(
                method = { productDetailScreenInteractor.getPage(pageType = pageType) },
                onSuccess = { url -> openWebView(url) },
                onLoading = { updateState { copy(isLoading = it) } }
            )
        }
    }

    private fun handleLink(url: String) {
        sendAction { ProductScreenAction.HandleLink(url = url) }
    }

    private fun openWebView(url: String) {
        sendAction { ProductScreenAction.OpenWebView(url = url) }
    }

    private fun selectSizeClick(size: UiProductSize) {
        updateState {
            copy(
                product = product.copy(
                    sizes = product.sizes?.map { uiProductSize ->
                        uiProductSize.copy(isSelected = uiProductSize.id == size.id)
                    },
                ),
                productStatus = handleProductStatus(size = size),
                selectedSize = size,
                isShowSelectSizeDialog = if (toBuyInOneClickActive) {
                    false
                } else {
                    isShowSelectSizeDialog
                }
            )
        }

        if (viewState.toBuyInOneClickActive) {
            navigateToBuyInOneClickScreen(size)
        }
    }

    private fun sendEmailToNotice() {
        runMethod(
            method = {
                productDetailScreenInteractor.sendEmailToNotice(
                    productId = viewState.productId,
                    email = viewState.email,
                    mindBoxId = 0L
                )
            },
            onSuccess = {
                updateState {
                    copy(
                        isShowSuccessSubscribeDialog = true
                    )
                }
            },
            onLoading = { updateState { copy(isLoading = it) } }
        )
    }

    private fun handleEmailChanged(text: String) {
        updateState { copy(email = text) }
    }

    private fun handleBadgeClick() {
        launchViewModelScope {
            val categoryId = productDetailScreenInteractor.getCategoryId().getOrNull()

            viewState.product.fashionYearUrl?.let {
                navigateToCatalogProducts(
                    sectionId = categoryId,
                    brandId = null,
                    title = viewState.product.fashionYear,
                    filters = listOf(it.value),
                    fromBrands = false
                )
            }
        }
    }

    private fun handleBuyToOneClick() {
        when {
            viewState.isEmptySizes || viewState.selectedSize != null -> {
                navigateToBuyInOneClickScreen()
            }

            else -> {
                updateState {
                    copy(
                        isShowSelectSizeDialog = true,
                        toBuyInOneClickActive = true
                    )
                }
            }
        }
    }

    private fun handleAddToBasketClick() {
        when {
            viewState.isEmptySizes || viewState.selectedSize != null -> {
                addToBasket()
            }

            else -> {
                updateState { copy(isShowSelectSizeDialog = true) }
            }
        }
    }

    private fun addToBasket() {
        runMethod(
            method = { productDetailScreenInteractor.addToBasket(product = viewState.product.generateProduct()) },
            onSuccess = {
                updateState {
                    copy(
                        isShowSuccessAddToBasketDialog = true,
                        isShowSubscribeDialog = false,
                    )
                }
            },
            onErrorMessage = { updateState { copy(errorMessage = it) } },
            onLoading = { updateState { copy(isLoading = it) } }
        )
    }

    private fun updateProductFavorites(newProduct: Product) {
        val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
            throwable.printStackTrace()
        }

        viewModelScope.launch(exceptionHandler) {
            awaitAll(
                async {

                    updateState {
                        copy(
                            product = product.copy(
                                isFavorite = if (product.id == newProduct.id) {
                                    newProduct.isFavorite
                                } else {
                                    product.isFavorite
                                }
                            )
                        )
                    }
                },

                async {
                    updateState {
                        copy(
                            imageOnTheModel = updateProductList(
                                oldList = imageOnTheModel,
                                product = newProduct
                            )
                        )
                    }
                },
                async {
                    updateState {
                        copy(
                            alternativesProducts = updateProductList(
                                oldList = alternativesProducts,
                                product = newProduct
                            )
                        )
                    }
                },
                async {
                    updateState {
                        copy(
                            relatedProducts = updateProductList(
                                oldList = relatedProducts,
                                product = newProduct
                            )
                        )
                    }
                },
                async {
                    updateState {
                        copy(
                            watchRecentlyProducts = updateProductList(
                                oldList = watchRecentlyProducts,
                                product = newProduct
                            )
                        )
                    }
                },
                async {
                    updateState {
                        copy(setList = updateProductList(oldList = setList, product = newProduct))
                    }
                },
            )
        }
    }

    private fun updateProductList(
        oldList: List<Product>,
        product: Product,
    ): List<Product> {
        oldList.find { it.id == product.id } ?: return oldList
        return oldList.map { item ->
            item.copy(isFavorite = if (item.id == product.id) product.isFavorite else item.isFavorite)
        }
    }

    private fun initFavorite(product: Product) {
        runMethod(
            method = { productDetailScreenInteractor.initFavorite(product) },
            onErrorMessage = { updateState { copy(errorMessage = it) } },
        )
    }

    private fun copyCode() {
        launchViewModelScope {
            updateState { copy(isCopyCode = true) }
            delay(5000)
            updateState { copy(isCopyCode = false) }
        }
    }

    private fun infoTabChanged(item: UiTabProductInfoItem) {
        updateState {
            copy(productInfoTabs = productInfoTabs.map {
                it.copy(selected = item.id == it.id)
            })
        }
    }

    private fun openFullScreenImage(position: Int) {
        sendAction {
            ProductScreenAction.ShowFullImageViewer(
                currentPosition = position,
                images = viewState.product.imagesUrls
            )
        }
    }

    private fun navigateToBasket() {
        sendAction { ProductScreenAction.NavigateToBasket }
    }

    private fun navigateToTableSizesScreen() {
//        navigateTo(
//            Screens.tableSizesScreen(
//                qualifier = qualifier,
//                productTableSize = viewState.tableSize
//            )
//        )
    }

    private fun navigateToProduct(productId: String, recommendationBlockType: ProductViewType?) {
//        navigateTo(
//            Screens.productDetailScreen(
//                qualifier = qualifier,
//                productId = productId,
//                recommendationBlock = recommendationBlockType?.name
//            )
//        )
    }

    private fun navigateToBuyInOneClickScreen(selectedSize: UiProductSize? = viewState.product.sizes?.firstOrNull { it.isSelected }) {
        viewState.product.let { detail ->
            updateState { copy(toBuyInOneClickActive = false) }
//            analytics.sendEvent(ViewOneClickEvent(detail.id))
//            navigateTo(
//                Screens.buyInOneClickScreen(
//                    qualifier = qualifier,
//                    data = BuyOneClickItem(
//                        sizeId = selectedSize?.id.orEmpty(),
//                        itemId = detail.id,
//                        imageProduct = detail.imagesUrls.firstOrNull().orEmpty(),
//                        brandName = detail.brand,
//                        model = detail.model,
//                        sizeName = selectedSize?.fullName.orEmpty(),
//                        currency = detail.currency,
//                        cashback = detail.cashback,
//                        productPrice = detail.price,
//                        productDiscount = detail.discountPrice
//                    )
//                )
//            )
        }
    }

    private fun navigateToCatalogFromComponentButton(btnProduct: UiBtnProduct) {
        viewModelScope.launch {
            val categoryId = productDetailScreenInteractor.getCategoryId().getOrNull()

//            val catalogItem = when (btnProduct.type) {
//                UiBtnProduct.BtnType.Brand -> CatalogItem(
//                    sectionId = categoryId.orEmpty(),
//                    title = btnProduct.title,
//                    brandId = btnProduct.id,
//                    catalogType = CatalogItem.CatalogType.BRAND,
//                    searchKey = btnProduct.title
//                )
//
//                UiBtnProduct.BtnType.BrandSection -> CatalogItem(
//                    sectionId = categoryId.orEmpty(),
//                    title = btnProduct.title,
//                    brandId = btnProduct.id,
//                    catalogType = CatalogItem.CatalogType.SEARCH,
//                    searchKey = btnProduct.title
//                )
//
//                UiBtnProduct.BtnType.Section -> CatalogItem(
//                    sectionId = btnProduct.id,
//                    title = btnProduct.title,
//                    catalogType = CatalogItem.CatalogType.SEARCH,
//                    searchKey = btnProduct.title
//                )
//            }
//
//            navigateTo(
//                Screens.toCatalogProducts(
//                    qualifier = qualifier,
//                    catalogItem = catalogItem
//                )
//            )
        }
    }

    private fun navigateToCatalogProducts(
        sectionId: String? = null,
        title: String,
        filters: List<String>?,
        brandId: String?,
        fromBrands: Boolean
    ) {
        viewModelScope.launch {
            val categoryId = productDetailScreenInteractor.getCategoryId().getOrNull()

//            navigateTo(
//                Screens.toCatalogProducts(
//                    qualifier = qualifier,
//                    catalogItem = CatalogItem(
//                        sectionId = sectionId ?: viewState.sectionId ?: categoryId.orEmpty(),
//                        brandId = brandId,
//                        title = title,
//                        catalogType = if (fromBrands) {
//                            CatalogItem.CatalogType.BRAND
//                        } else {
//                            CatalogItem.CatalogType.SECTION
//                        },
//                        searchKey = if (!fromBrands) title else null
//                    ),
//                    filter = ArgumentFilterValues(
//                        filters = filters.orEmpty(),
//                        sort = null
//                    )
//                )
//            )
        }
    }

    private fun loadDetail(
        productId: String,
        recommendationBlockName: String?
    ) {
        updateState {
            copy(
                productId = productId,
                sectionId = sectionId,
                state = ProductScreenState.State.Loading
            )
        }

        launchViewModelScope {
            runCatching {
                productDetailScreenInteractor.loadScreenData(
                    productId = productId,
                    sizesIds = viewState.product.sizes?.map { it.id.toInt() }.orEmpty(),
                    recommendationBlock = recommendationBlockName,
                    onProductDetail = {
                        onSuccess { detail ->
                            val selectedSize = detail.sizes?.firstOrNull { it.isSelected }
                            updateState {
                                copy(
                                    product = detail,
                                    state = ProductScreenState.State.Default,
                                    productStatus = handleProductStatus(
                                        product = detail,
                                        size = selectedSize
                                    ),
                                    selectedSize = selectedSize,
                                    contentItems = configureContentItems(product = detail)
                                )
                            }
                        }.onFailure {
                            updateState {
                                copy(
                                    error = it,
                                    state = ProductScreenState.State.Error(
                                        error = it,
                                        errorMessage = it.message.orEmpty()
                                    )
                                )
                            }
                        }
                    },
                    onImageOnModel = {
                        onSuccess { result ->
                            if (result.isEmpty()) return@onSuccess
                            updateState {
                                copy(
                                    imageOnTheModel = result,
                                    contentItems = configureContentItems(isImageOnModel = result.isNotEmpty())
                                )
                            }
                        }
                    },
                    onTableSize = {
                        onSuccess { result ->
                            updateState { copy(tableSize = result) }
                        }
                    },
                    onSetItems = {
                        onSuccess { result ->
                            if (result.isEmpty()) return@onSuccess
                            updateState {
                                copy(
                                    setList = result,
                                    contentItems = configureContentItems(isSetItems = result.isNotEmpty())
                                )
                            }
                        }
                    },
                    onRecommendAlternatives = {
                        onSuccess { result ->
                            if (result.isEmpty()) return@onSuccess
                            updateState {
                                copy(
                                    alternativesProducts = result,
                                    contentItems = configureContentItems(isRecommendAlternatives = result.isNotEmpty())
                                )
                            }
                        }
                    },
                    onRecommendRelated = {
                        onSuccess { result ->
                            if (result.isEmpty()) return@onSuccess
                            updateState {
                                copy(
                                    relatedProducts = result,
                                    contentItems = configureContentItems(isRecommendRelated = result.isNotEmpty())
                                )
                            }
                        }
                    },
                    onWatchRecently = {
                        onSuccess { result ->
                            if (result.isEmpty()) return@onSuccess
                            updateState {
                                copy(
                                    watchRecentlyProducts = result,
                                    contentItems = configureContentItems(isWatchRecently = result.isNotEmpty())
                                )
                            }
                        }
                    }
                )
            }.onFailure { error ->
                updateState {
                    copy(
                        state = ProductScreenState.State.Error(error, error.message.orEmpty()),
                        error = error
                    )
                }
            }
        }
    }

    private fun configureContentItems(
        product: UiProductDetail = viewState.product,
        isImageOnModel: Boolean = viewState.imageOnTheModel.isNotEmpty(),
        isSetItems: Boolean = viewState.setList.isNotEmpty(),
        isRecommendAlternatives: Boolean = viewState.alternativesProducts.isNotEmpty(),
        isRecommendRelated: Boolean = viewState.relatedProducts.isNotEmpty(),
        isWatchRecently: Boolean = viewState.watchRecentlyProducts.isNotEmpty(),
    ): List<ProductScreenContentItem> {
        return buildList {
            add(ProductScreenContentItem.PhotoSlider)
            add(ProductScreenContentItem.NameInfo)
            if (product.sizes.isNullOrEmpty() && product.subscribe) {
                add(ProductScreenContentItem.InReserve)
            }
            if (product.isAvailableToBuy) {
                add(ProductScreenContentItem.PriceInfo)
            }
            if (product.isAvailableToBuy && !product.splitPrice.isZeroOrNull()) {
                add(ProductScreenContentItem.SplitInfo)
            }
            if (product.otherColor.size >= 2) {
                add(ProductScreenContentItem.OtherColors)
            }
            if (product.isAvailableToBuy && !product.sizes.isNullOrEmpty()) {
                add(ProductScreenContentItem.SelectSize)
            }
            if (product.isAvailableToBuy && !product.prePayment.isNullOrBlank()) {
                add(ProductScreenContentItem.Prepayment)
            }

            if (product.isAvailableToBuy) {
                add(ProductScreenContentItem.AdditionalInfo)
            }

            if (product.btnComponents.isNotEmpty()) {
                add(ProductScreenContentItem.Buttons)
            }

            add(ProductScreenContentItem.DetailInfo)

            if (isImageOnModel) {
                add(ProductScreenContentItem.ImageOnModel)
            }
            if (isSetItems) {
                add(ProductScreenContentItem.SetList)
            }
            if (isRecommendAlternatives) {
                add(ProductScreenContentItem.AlternativesList)
            }
            if (isRecommendRelated) {
                add(ProductScreenContentItem.RelatedList)
            }
            if (isWatchRecently) {
                add(ProductScreenContentItem.WatchRecentlyList)
            }
        }
    }
}