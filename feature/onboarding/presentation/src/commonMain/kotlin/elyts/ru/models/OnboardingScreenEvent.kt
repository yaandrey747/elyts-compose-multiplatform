package elyts.ru.models

internal sealed interface OnboardingScreenEvent {
    data object OnGeoLocation : OnboardingScreenEvent
    data object OffGeoLocation : OnboardingScreenEvent
    data object DeniedLocation: OnboardingScreenEvent
    data object GrantedLocation: OnboardingScreenEvent
    data object NavigateToMainScreen: OnboardingScreenEvent
    data object CloseFlow: OnboardingScreenEvent
    data class SaveLocation(val location: LocationData?): OnboardingScreenEvent
    data class SaveCity(val city: String?): OnboardingScreenEvent
}