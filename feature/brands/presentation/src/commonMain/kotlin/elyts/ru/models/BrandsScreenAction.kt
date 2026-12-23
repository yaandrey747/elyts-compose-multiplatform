package elyts.ru.models

import androidx.compose.runtime.Immutable

@Immutable
internal sealed interface BrandsScreenAction {
    data object ShowBasket : BrandsScreenAction
}