package elyts.ru

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.NonRestartableComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import elyts.ru.dialogs.CityConfirmationDialog
import elyts.ru.dialogs.SearchCityDialog
import elyts.ru.models.SearchCityDialogAction
import elyts.ru.models.SearchCityDialogEvent
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import models.CityItem
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@NonRestartableComposable
fun NavDestinationScope<Unit>.SelectCityFlow(
    locationCityName: String,
    cityItem: CityItem?,
    showSearchCityDialog: Boolean,
    showConfirmationCityDialog: Boolean,
    onDismissFlow: () -> Unit = {},
    onDismissSearch: () -> Unit = {},
    onSuccessFlow: () -> Unit = {},
) {
    val viewModel = koinTiamatViewModel<SearchCityViewModel> { parametersOf(cityItem) }

    val state by viewModel.viewStates().collectAsStateWithLifecycle()
    val searchCityDialogState = rememberModalBottomSheetState(true)
    val confirmationCityDialogState = rememberModalBottomSheetState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(showSearchCityDialog, showConfirmationCityDialog) {
        viewModel.obtainEvent(
            SearchCityDialogEvent.ShowDialogs(
                showConfirmedCityDialog = showConfirmationCityDialog,
                showSearchCityDialog = showSearchCityDialog
            )
        )
    }

    LaunchedEffect(cityItem) {
        viewModel.obtainEvent(
            SearchCityDialogEvent.SaveCity(cityItem)
        )
    }

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                SearchCityDialogAction.OnBack -> onDismissSearch()
                SearchCityDialogAction.SuccessSelected -> onSuccessFlow()

                null -> {}
            }
        }
    }

    if (state.isShowSearchDialog) {
        SearchCityDialog(
            onDismiss = {
                coroutineScope.launch {
                    launch {
                        viewModel.obtainEvent(
                            SearchCityDialogEvent.SelectCityEvent.OnDismissDialog
                        )
                    }

                    launch { onDismissSearch() }
                }
            },
            onBack = {
                viewModel.obtainEvent(SearchCityDialogEvent.SelectCityEvent.OnBack)
            },
            sheetState = searchCityDialogState,
            searchQuery = state.searchQuery,
            isLoading = state.isLoading,
            resultCityList = state.searchResult,
            recommendationCityList = state.recommendationCities,
            onSearchTextChanged = {
                viewModel.obtainEvent(SearchCityDialogEvent.SelectCityEvent.SearchQueryChanged(it))
            },
            onItemClick = {
                viewModel.obtainEvent(SearchCityDialogEvent.SelectCityEvent.SelectCity(it))
            }
        )
    }

    if (state.isShowConfirmationCityDialog) {
        CityConfirmationDialog(
            locationCityName = locationCityName,
            cityName = state.cityItem?.title.orEmpty(),
            sheetState = confirmationCityDialogState,
            onClose = { onDismissFlow() },
            onDismiss = { onDismissFlow() },
            confirmed = { viewModel.obtainEvent(SearchCityDialogEvent.ConfirmedCityEvent.ConfirmedClick) },
            selectOther = { viewModel.obtainEvent(SearchCityDialogEvent.ConfirmedCityEvent.SelectOtherClick) }
        )
    }
}