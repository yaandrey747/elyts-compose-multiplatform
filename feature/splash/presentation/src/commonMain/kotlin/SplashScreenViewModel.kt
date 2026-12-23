import components.base.BaseViewModel
import kotlinx.coroutines.delay
import models.SplashScreenAction
import models.SplashScreenEvent
import models.SplashScreenState
import usecase.SplashInteractor

internal class SplashScreenViewModel(
    private val interactor: SplashInteractor
): BaseViewModel<SplashScreenState, SplashScreenAction, SplashScreenEvent>(
    defaultState = SplashScreenState
) {
    override fun obtainEvent(viewEvent: SplashScreenEvent) {
        when (viewEvent) {
            SplashScreenEvent.LoadingData -> loadingData()
        }
    }

    private fun loadingData() {
        launchViewModelScope {
            interactor.initUserUUID()

            runCatching {
                val isEmptyCategory = interactor.categoryIdIsEmpty()
                val isEmptyCity = interactor.selectedCityIsEmpty()

                isEmptyCategory to isEmptyCity
            }.onSuccess { (emptyCategory, emptyCity) ->
                when {
                    emptyCategory -> navigateToWelcomeScreen()
                    emptyCity -> navigateToOnBoarding()
                    else -> navigateToMainFlow()
                }
            }
        }
    }

    private fun navigateToMainFlow() {
        sendAction { SplashScreenAction.NavigateToMainFlow }
    }

    private fun navigateToWelcomeScreen() {
        sendAction { SplashScreenAction.NavigateToWelcomeScreen }
    }

    private fun navigateToOnBoarding() {
        sendAction { SplashScreenAction.NavigateToOnBoardingScreen }
    }
}