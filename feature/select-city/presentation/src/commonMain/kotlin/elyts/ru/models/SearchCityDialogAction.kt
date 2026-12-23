package elyts.ru.models

import androidx.compose.runtime.Immutable

@Immutable
sealed interface SearchCityDialogAction {
    data object OnBack: SearchCityDialogAction
    data object SuccessSelected: SearchCityDialogAction
}