package elyts.ru

import Screens
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import com.composegears.tiamat.navController
import elyts.ru.models.OnboardingScreenAction
import elyts.ru.models.OnboardingScreenEvent
import elyts.ru.shared.LocationManager
import kotlinx.coroutines.flow.collectLatest
import shared.LocalBottomNavVisibility
import shared.LocalSystemAppearanceState

@Composable
fun NavDestinationScope<Unit>.OnBoardingScreen(screens: Screens) {
    val navController = navController()
    val viewModel = koinTiamatViewModel<OnBoardingViewModel>()
    val localBottomNavVisible = LocalBottomNavVisibility.current
    val systemAppearance = LocalSystemAppearanceState.current
    val state by viewModel.viewStates().collectAsStateWithLifecycle()
    var isGetLocation by remember { mutableStateOf(false) }

    val locationManager = remember { LocationManager() }

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                OnboardingScreenAction.NavigateToMain ->
                    navController.replace(screens.screensFlow.mainFlow)

                null -> {}
            }
        }
    }

    DisposableEffect(Unit) {
        localBottomNavVisible.value = false
        systemAppearance.value = true
        onDispose {
            localBottomNavVisible.value = true
            systemAppearance.value = false
        }
    }


    Box(modifier = Modifier.fillMaxSize()) {
        OnboardingContent(eventHandler = viewModel::obtainEvent)

        if (state.isOnLocation && !state.isGranted) {
            locationManager.GetLocationCity {
                viewModel.obtainEvent(OnboardingScreenEvent.SaveCity(it))
            }
        }

        if (isGetLocation && !state.isGettingLocation) {
            locationManager.GetLocationCity {
                viewModel.obtainEvent(OnboardingScreenEvent.SaveCity(it))
            }
        }

        SelectCityFlow(
            locationCityName = state.cityName,
            cityItem = state.cityItem,
            showSearchCityDialog = false,
            showConfirmationCityDialog = state.showSelectCityFlow,
            onSuccessFlow = { viewModel.obtainEvent(OnboardingScreenEvent.NavigateToMainScreen) },
            onDismissFlow = { viewModel.obtainEvent(OnboardingScreenEvent.CloseFlow) }
        )
    }
}