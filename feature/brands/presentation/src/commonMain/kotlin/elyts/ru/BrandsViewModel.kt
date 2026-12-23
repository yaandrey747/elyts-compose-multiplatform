package elyts.ru

import components.base.BaseViewModel
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.brands_screen_favorites_title
import elyts.core.common.generated.resources.brands_screen_populars_title
import elyts.ru.interactor.BrandsInteractor
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItem
import elyts.ru.models.BrandUI
import elyts.ru.models.BrandsScreenAction
import elyts.ru.models.BrandsScreenEvent
import elyts.ru.models.BrandsScreenState
import elyts.ru.models.id
import elyts.ru.models.isFavorite
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import models.TabCategoryItem


internal class BrandsViewModel(
    private val interactor: BrandsInteractor,
) : BaseViewModel<BrandsScreenState, BrandsScreenAction, BrandsScreenEvent>(
    defaultState = BrandsScreenState(),
) {
    private val searchTextState = MutableSharedFlow<String>()

    init {
        subscribeSearchTextChangedState()
        subscribeTabItemCategory()

        getCategoryId()
//        loadData()
    }

    override fun obtainEvent(viewEvent: BrandsScreenEvent) {
        when (viewEvent) {
            BrandsScreenEvent.SearchIconClick -> showBasketBottomSheet()
            is BrandsScreenEvent.BrandClick -> navigateToCatalog(viewEvent.brand)
            is BrandsScreenEvent.FavoriteClick -> initFavorite(viewEvent.brand)
            is BrandsScreenEvent.SearchBrandChanged -> searchQueryChanged(viewEvent.query)
            is BrandsScreenEvent.TabItemClick -> changeTab(viewEvent.tabCategoryItem)
            BrandsScreenEvent.Refresh -> loadData()
            is BrandsScreenEvent.UpdateBasketCount -> changeBasketBadgeCount(viewEvent.count)
            BrandsScreenEvent.CheckSelectedTabCategory -> checkSelectedTabCategory()
        }
    }

    private fun getCategoryId() {
        launchViewModelScope {
            runCatching {
                val id = interactor.getCategoryId() ?: return@launchViewModelScope
                updateState { copy(categoryId = id) }

                loadTabs()
                loadBrands(id, null)
            }
        }
    }

    private fun checkSelectedTabCategory() {
        viewModelScope.launch {
            val categoryId = interactor.getCategoryId()
            if (categoryId == viewState.categoryId) return@launch
            updateState { copy(tabs = tabs.map { it.copy(selected = it.id == categoryId) }) }
        }
    }

    private fun changeBasketBadgeCount(count: Int) {
        updateState { copy(basketItemCount = count) }
    }

    private fun subscribeSearchTextChangedState() {
        launchViewModelScope {
            searchTextState
                .debounce(400)
                .collectLatest { text ->
                    loadBrands(
                        categoryId = viewState.categoryId,
                        searchKey = text
                    )
                }
        }
    }

    private fun subscribeTabItemCategory() {
        launchViewModelScope {
//            categoryDataStorage.categoryState.collect { id ->
//                if (viewState.tabs.isEmpty()) return@collect
//                id ?: return@collect
//
//                loadBrands(id, searchKey = viewState.searchQuery)
//                updateState {
//                    copy(tabs = tabs.map { it.copy(selected = it.id == id) })
//                }
//            }
        }
    }

    private fun loadData() {
        launchViewModelScope {
//            val categoryId =
//                viewState.tabs.firstOrNull { it.selected }?.id
//                    ?: categoryDataStorage.getCategoryId()
//                    ?: return@launchViewModelScope

            loadTabs()
//            loadBrands(categoryId, null)
        }
    }

    private fun loadTabs() {
        runMethod(
            method = { interactor.getTabs() },
            onSuccess = { result ->
                val tabs = result.mapIndexed { index, tabCategoryItem ->
                    if (viewState.categoryId.isBlank()) {
                        tabCategoryItem.copy(
                            selected = index == 0
                        )
                    } else {
                        tabCategoryItem.copy(
                            selected = tabCategoryItem.id == viewState.categoryId
                        )
                    }
                }
                updateState {
                    copy(tabs = tabs)
                }
            }
        )
    }

    private suspend fun loadBrands(categoryId: String, searchKey: String? = viewState.searchQuery) {
        updateState { copy(isLoading = true) }

        runCatching {
            val brandsItems = interactor.getAllBrands(categoryId, searchKey).getOrThrow().result
            val brandPopular = interactor.getPopularBrands(categoryId).getOrThrow().result

            brandsItems to brandPopular
        }.onSuccess { (brandsItems, brandsPopular) ->
            updateState {
                copy(
                    isLoading = false,
                    state = BrandsScreenState.State.Default,
                    data = generateUiData(
                        isDefault = searchKey.isNullOrBlank(),
                        isSearch = !searchKey.isNullOrBlank(),
                        favoriteBrands = emptyList(),
                        popularBrands = brandsPopular.orEmpty(),
                        brandsList = brandsItems.orEmpty()
                    ),
                    alphabet = brandsItems?.map { it.letter.uppercase() }?.distinct().orEmpty()
                )
            }
        }
    }

    private fun generateUiData(
        isDefault: Boolean,
        isSearch: Boolean,
        favoriteBrands: List<BrandElement>,
        popularBrands: List<BrandElement>,
        brandsList: List<BrandItem>
    ): List<BrandUI> {
        val dataList = mutableListOf<BrandUI>()
        return when {
            isDefault -> {
                if (favoriteBrands.isNotEmpty()) {
                    dataList.add(
                        BrandUI.Title(Res.string.brands_screen_favorites_title)
                    )

                    dataList.addAll(favoriteBrands.map {
                        BrandUI.BrandImage(
                            id = it.id,
                            title = it.title,
                            imageUrl = it.imageUrl,
                            isFavorite = it.isFavorite
                        )
                    })
                }

                if (popularBrands.isNotEmpty()) {
                    dataList.add(
                        BrandUI.Title(Res.string.brands_screen_populars_title)
                    )

                    dataList.addAll(popularBrands.map { element ->
                        BrandUI.BrandImage(
                            id = element.id,
                            title = element.title,
                            imageUrl = element.imageUrl,
                            isFavorite = favoriteBrands.any { it.id == element.id }
                        )
                    })
                }

                if (brandsList.isNotEmpty()) {
                    brandsList.forEach { item ->
                        dataList.add(BrandUI.Letter(item.letter))
                        dataList.addAll(
                            item.elements.map { element ->
                                BrandUI.BrandItem(
                                    id = element.id,
                                    title = element.title,
                                    isFavorite = favoriteBrands.any { it.id == element.id }
                                )
                            }
                        )
                    }
                }

                dataList
            }

            isSearch -> {
                if (brandsList.isNotEmpty()) {
                    brandsList.forEach { item ->
                        dataList.add(BrandUI.Letter(item.letter))
                        dataList.addAll(
                            item.elements.map { element ->
                                BrandUI.BrandItem(
                                    id = element.id,
                                    title = element.title,
                                    isFavorite = favoriteBrands.any { it.id == element.id }
                                )
                            }
                        )
                    }
                }

                dataList
            }

            else -> emptyList()
        }
    }

    private fun searchQueryChanged(text: String) {
        updateState {
            copy(
                state = if (text.isBlank()) {
                    BrandsScreenState.State.Preload
                } else {
                    BrandsScreenState.State.Search
                },
                searchQuery = text,
                data = emptyList()
            )
        }

        if (text.isBlank()) {
            viewModelScope.launch {
                loadBrands(
                    categoryId = viewState.categoryId ?: return@launch,
                    searchKey = null
                )
            }
        } else {
            viewModelScope.launch {
                searchTextState.emit(text)
            }
        }
    }

    private fun changeTab(item: TabCategoryItem) {
//        analytics.sendEvent(ViewBrandListEvent(item.id))
        saveCategoryId(item.id)
        updateState { copy(tabs = tabs.map { it.copy(selected = it.id == item.id) }) }
        launchViewModelScope {
            loadBrands(item.id)
        }
    }

    private fun navigateToCatalog(brand: BrandUI) {
//        analytics.sendEvent(ViewBrandEvent(brand.id(), brand.title()))
//        navigateTo(
//            screen = Screens.toCatalogProducts(
//                qualifier = qualifier,
//                catalogItem = CatalogItem(
//                    sectionId = categoryId ?: return,
//                    title = brand.title(),
//                    brandId = brand.id(),
//                    catalogType = CatalogItem.CatalogType.BRAND,
//                    searchKey = viewState.searchQuery
//                )
//            )
//        )
    }

    private fun initFavorite(brand: BrandUI) {
        if (brand.isFavorite()) {
            removeBrandFromFavorite(brand)
        } else {
            addBrandToFavorite(brand)
        }
    }

    private fun addBrandToFavorite(brand: BrandUI) {
        runMethod(
            method = { interactor.changeFavorite(itemId = brand.id(), BrandFavoriteAction.ADD) },
            onSuccess = {
                viewModelScope.launch {
                    updateState {
                        copy(
                            data = data.map {
                                when (it) {
                                    is BrandUI.BrandImage -> {
                                        it.copy(
                                            isFavorite = if (brand.id() == it.id) {
                                                true
                                            } else {
                                                it.isFavorite
                                            }
                                        )
                                    }

                                    is BrandUI.BrandItem -> {
                                        it.copy(
                                            isFavorite = if (brand.id() == it.id) {
                                                true
                                            } else {
                                                it.isFavorite
                                            }
                                        )
                                    }

                                    is BrandUI.Letter -> it.copy()
                                    is BrandUI.Title -> it.copy()
                                }
                            }
                        )
                    }
                    loadBrands(viewState.categoryId ?: return@launch, viewState.searchQuery)
                }
            }
        )
    }

    private fun removeBrandFromFavorite(brand: BrandUI) {
        runMethod(
            method = {
                interactor.changeFavorite(
                    itemId = brand.id(),
                    BrandFavoriteAction.DELETE
                )
            },
            onSuccess = {
                viewModelScope.launch {
                    updateState {
                        copy(
                            data = data.map {
                                when (it) {
                                    is BrandUI.BrandImage -> {
                                        it.copy(
                                            isFavorite = if (brand.id() == it.id) {
                                                false
                                            } else {
                                                it.isFavorite
                                            }
                                        )
                                    }

                                    is BrandUI.BrandItem -> {
                                        it.copy(
                                            isFavorite = if (brand.id() == it.id) {
                                                false
                                            } else {
                                                it.isFavorite
                                            }
                                        )
                                    }

                                    is BrandUI.Letter -> it.copy()
                                    is BrandUI.Title -> it.copy()
                                }
                            }
                        )
                    }
                    loadBrands(viewState.categoryId ?: return@launch, viewState.searchQuery)
                }
            }
        )
    }

    private fun showBasketBottomSheet() {
        viewAction = BrandsScreenAction.ShowBasket
    }

    private fun saveCategoryId(categoryId: String) = launchViewModelScope {
        interactor.saveCategory(categoryId)
    }
}