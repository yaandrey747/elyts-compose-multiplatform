package presentation

import NavConst
import Screens
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import com.composegears.tiamat.navController
import components.components.ScreenContainer
import kotlinx.coroutines.flow.collectLatest
import presentation.models.HomeScreenAction
import shared.LocalBottomNavVisibility

@Composable
fun NavDestinationScope<Unit>.HomeScreen(screens: Screens) {
    val viewModel = koinTiamatViewModel<HomeScreenViewModel>()
    val state by viewModel.viewStates().collectAsStateWithLifecycle()
    val navController = navController()
    val visibleBottomNav = LocalBottomNavVisibility.current

    LaunchedEffect(Unit) {
        visibleBottomNav.value = true
    }

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                is HomeScreenAction.NavigateToCatalog -> TODO()
                HomeScreenAction.NavigateToGlobalSearch -> TODO()
                is HomeScreenAction.NavigateToProduct ->
                    navController.navigate(
                        dest = screens.productDetailScreenDest,
                        navArgs = NavConst.Arguments.ProductDetailScreenArgs(
                            productId = action.productId,
                            sectionId = action.sectionId,
                            recommendationBlock = action.recommendationBlock
                        )
                    )

                is HomeScreenAction.OpenLinkUrl -> TODO()
                HomeScreenAction.ShowBasketDialog -> TODO()
                null -> TODO()
            }
        }
    }

    ScreenContainer {
        HomeScreenContent(
            state = state,
            eventHandler = viewModel::obtainEvent
        )
    }
}