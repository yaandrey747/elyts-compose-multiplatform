import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import com.composegears.tiamat.navController
import kotlinx.coroutines.flow.collectLatest
import models.WelcomeScreenAction

@Composable
fun NavDestinationScope<Unit>.WelcomeScreen(screens: Screens) {
    val viewModel = koinTiamatViewModel<WelcomeScreenViewModel>()
    val navController = navController()

    val state by viewModel.viewStates().collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                WelcomeScreenAction.NavigateToMainFlow -> {
                    navController.replace(screens.screensFlow.mainFlow)
                }
                WelcomeScreenAction.NavigateToOnBoarding -> {
                    navController.replace(screens.onBoardingScreenDest)
                }
                null -> Unit
            }
        }
    }

    WelcomeScreenContent(
        state = state,
        eventHandler = viewModel::obtainEvent
    )
}