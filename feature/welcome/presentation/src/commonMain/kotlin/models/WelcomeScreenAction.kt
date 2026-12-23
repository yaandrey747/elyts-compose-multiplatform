package models

import androidx.compose.runtime.Immutable

@Immutable
internal sealed interface WelcomeScreenAction {
    data object NavigateToMainFlow: WelcomeScreenAction
    data object NavigateToOnBoarding: WelcomeScreenAction
}