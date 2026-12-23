package elyts.ru.models

import androidx.compose.runtime.Immutable
import models.CityItem

@Immutable
sealed interface SearchCityDialogEvent {
    data class ShowDialogs(
        val showConfirmedCityDialog: Boolean,
        val showSearchCityDialog: Boolean
    ): SearchCityDialogEvent

    data class SaveCity(
        val cityItem: CityItem?
    ): SearchCityDialogEvent

    sealed interface SelectCityEvent : SearchCityDialogEvent {
        data class SearchQueryChanged(val text: String) : SelectCityEvent
        data class SelectCity(val item: CityItem) : SelectCityEvent
        data object OnBack : SelectCityEvent
        data object OnDismissDialog: SelectCityEvent
    }

    sealed interface ConfirmedCityEvent : SearchCityDialogEvent {
        data object ConfirmedClick : ConfirmedCityEvent
        data object SelectOtherClick: ConfirmedCityEvent
        data object OnDismissDialog: ConfirmedCityEvent
    }
}