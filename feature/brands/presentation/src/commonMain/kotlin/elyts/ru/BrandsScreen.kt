package elyts.ru

import Screens
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import com.composegears.tiamat.navController
import elyts.ru.models.BrandsScreenAction
import kotlinx.coroutines.flow.collectLatest

@Composable
fun NavDestinationScope<Unit>.BrandsScreen(screens: Screens) {
    val navController = navController()
    val viewModel = koinTiamatViewModel<BrandsViewModel>()
    val state by viewModel.viewStates().collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                BrandsScreenAction.ShowBasket ->
                    navController.parent?.popToTop(screens.screensFlow.basketFlow)
                null -> Unit
            }
        }
    }

    BrandsScreenContent(
        state = state,
        eventHandler = viewModel::obtainEvent
    )
}