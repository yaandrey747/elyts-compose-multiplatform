package elyts.ru.models

import androidx.compose.runtime.Stable
import models.CityItem

@Stable
data class SearchCityDialogState(
    val isLoading: Boolean = true,
    val cityItem: CityItem? = null,
    val searchQuery: String = "",
    val searchResult: List<CityItem> = emptyList(),
    val recommendationCities: List<CityItem> = emptyList(),
    val isEmptyResult: Boolean = false,
    val isShowConfirmationCityDialog: Boolean = false,
    val isShowSearchDialog: Boolean = false
)
