package elyts.ru

import components.base.BaseViewModel
import dataSotrages.SelectedCityDataStorage
import elyts.ru.models.SearchCityDialogAction
import elyts.ru.models.SearchCityDialogEvent
import elyts.ru.models.SearchCityDialogState
import elyts.ru.usecase.GetCityListUseCase
import elyts.ru.usecase.GetTopCitiesListUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import models.CityItem

internal class SearchCityViewModel(
    cityItem: CityItem?,
    private val getCityListUseCase: GetCityListUseCase,
    private val getTopCitiesListUseCase: GetTopCitiesListUseCase,
    private val selectedCityDataStorage: SelectedCityDataStorage,
) : BaseViewModel<SearchCityDialogState, SearchCityDialogAction, SearchCityDialogEvent>(
    defaultState = SearchCityDialogState(cityItem = cityItem),
) {
    private val searchTextState = MutableStateFlow("")
    private val dbText = searchTextState.debounce(300)
        .distinctUntilChanged()

    init {
        loadDefaultCityList()

        viewModelScope.launch {
            selectedCityDataStorage.getCityFlow().collect { cityItem ->
                updateState { copy(cityItem = cityItem) }
            }
        }

        viewModelScope.launch {
            dbText.collect { text ->
                when {
                    text.isBlank() -> {
                        updateState {
                            copy(
                                searchResult = emptyList(),
                                isEmptyResult = false
                            )
                        }
                    }

                    text.length >= 3 -> loadCity(text)
                }
            }
        }
    }

    override fun obtainEvent(viewEvent: SearchCityDialogEvent) {
        when (viewEvent) {
            SearchCityDialogEvent.SelectCityEvent.OnBack -> handleBackClick()
            SearchCityDialogEvent.ConfirmedCityEvent.ConfirmedClick -> handleConfirmedClick()
            SearchCityDialogEvent.ConfirmedCityEvent.SelectOtherClick -> handleOtherClick()
            is SearchCityDialogEvent.SelectCityEvent.SearchQueryChanged ->
                handleSearchQueryChanged(text = viewEvent.text)

            is SearchCityDialogEvent.SelectCityEvent.SelectCity -> handleSelectCity(viewEvent.item)
            SearchCityDialogEvent.ConfirmedCityEvent.OnDismissDialog -> {
                updateState { copy(isShowConfirmationCityDialog = false) }
            }

            SearchCityDialogEvent.SelectCityEvent.OnDismissDialog -> {
                updateState { copy(isShowSearchDialog = false) }
            }

            is SearchCityDialogEvent.ShowDialogs -> {
                updateState {
                    copy(
                        isShowSearchDialog = viewEvent.showSearchCityDialog,
                        isShowConfirmationCityDialog = viewEvent.showConfirmedCityDialog
                    )
                }
            }

            is SearchCityDialogEvent.SaveCity -> {
                updateState { copy(cityItem = viewEvent.cityItem) }
            }
        }
    }

    private fun handleBackClick() {
        updateState { copy(isShowSearchDialog = false) }
        sendAction { SearchCityDialogAction.OnBack }
    }

    private fun handleConfirmedClick() {
        viewModelScope.launch(Dispatchers.Main) {
            withContext(Dispatchers.IO) {
                selectedCityDataStorage.saveCity(item = viewState.cityItem ?: CityItem.MoscowCity)
            }

            updateState { copy(isShowConfirmationCityDialog = false) }
            sendAction { SearchCityDialogAction.SuccessSelected }
        }
    }

    private fun handleOtherClick() {
        updateState { copy(isShowSearchDialog = true) }
    }

    private fun handleSearchQueryChanged(text: String) {
        updateState { copy(searchQuery = text, isEmptyResult = false) }
        searchTextState.value = text
    }

    private fun handleSelectCity(cityItem: CityItem) {
        updateState {
            copy(
                cityItem = cityItem,
                searchResult = emptyList(),
                isShowConfirmationCityDialog = true,
                isShowSearchDialog = false
            )
        }
    }

    private fun loadCity(searchQuery: String) {
        runMethod(
            method = { getCityListUseCase.getCity(searchQuery) },
            onSuccess = { result ->
                updateState { copy(searchResult = result, isEmptyResult = result.isEmpty()) }
            },
            onLoading = { updateState { copy(isLoading = it) } }
        )
    }

    private fun loadDefaultCityList() {
        runMethod(
            method = { getTopCitiesListUseCase.getTopCities() },
            onSuccess = { result ->
                updateState { copy(recommendationCities = result) }
            },
            onLoading = { updateState { copy(isLoading = it) } }
        )
    }
}