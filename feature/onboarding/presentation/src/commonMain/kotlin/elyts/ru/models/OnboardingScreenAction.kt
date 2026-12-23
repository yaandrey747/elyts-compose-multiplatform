package elyts.ru.models

internal sealed interface OnboardingScreenAction {
    data object NavigateToMain : OnboardingScreenAction
}