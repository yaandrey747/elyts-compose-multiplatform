import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import com.composegears.tiamat.navController
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.new_logo
import kotlinx.coroutines.flow.collectLatest
import models.SplashScreenAction
import models.SplashScreenEvent
import org.jetbrains.compose.resources.painterResource

@Composable
fun NavDestinationScope<Unit>.SplashScreen(screens: Screens) {
    val viewModel = koinTiamatViewModel<SplashScreenViewModel>()
    val navController = navController()

    LaunchedEffect(Unit) {
        viewModel.obtainEvent(SplashScreenEvent.LoadingData)
    }

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                SplashScreenAction.NavigateToMainFlow -> {
                    navController.replace(screens.screensFlow.mainFlow)
                }

                SplashScreenAction.NavigateToOnBoardingScreen -> {
                    navController.replace(screens.onBoardingScreenDest)
                }

                SplashScreenAction.NavigateToWelcomeScreen -> {
                    navController.replace(screens.welcomeScreenDest)
                }

                null -> Unit
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val animationAlpha = animateFloatAsState(1f)

        Image(
            painter = painterResource(resource = Res.drawable.new_logo),
            contentDescription = null,
            modifier = Modifier.align(Alignment.Center).graphicsLayer {
                alpha = 0f
                alpha = animationAlpha.value
            }
        )
    }
}