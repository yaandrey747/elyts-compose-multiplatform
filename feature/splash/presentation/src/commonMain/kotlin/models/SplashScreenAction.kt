package models

import androidx.compose.runtime.Immutable

@Immutable
internal sealed interface SplashScreenAction {
    data object NavigateToMainFlow: SplashScreenAction
    data object NavigateToWelcomeScreen: SplashScreenAction
    data object NavigateToOnBoardingScreen: SplashScreenAction
}