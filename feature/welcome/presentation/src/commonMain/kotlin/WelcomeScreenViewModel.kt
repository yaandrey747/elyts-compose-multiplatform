import components.base.BaseViewModel
import interactor.WelcomeScreenInteractor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import models.TabCategoryItem
import models.WelcomeScreenAction
import models.WelcomeScreenEvent
import models.WelcomeScreenState


internal class WelcomeScreenViewModel(
    private val interactor: WelcomeScreenInteractor
): BaseViewModel<WelcomeScreenState, WelcomeScreenAction, WelcomeScreenEvent>(
    defaultState = WelcomeScreenState()
) {
    init {
        loadTabs()
    }

    override fun obtainEvent(viewEvent: WelcomeScreenEvent) {
        when (viewEvent) {
            is WelcomeScreenEvent.CategoryClick -> categoryClick(viewEvent.item)
        }
    }

    private fun loadTabs() {
        runMethod(
            method = { interactor.getTabCategoryItems() },
            onSuccess = {
                viewState = viewState.copy(
                    topItem = it.first(),
                    bottomItem = it[1]
                )
            }
        )
    }

    private fun categoryClick(item: TabCategoryItem) {
        launchViewModelScope {
            runCatching {
                withContext(Dispatchers.IO) { interactor.saveCategoryId(id = item.id) }
                interactor.isEmptySelectedCity()
            }.onSuccess { isEmptyCity ->
                if (isEmptyCity) {
                    navigateToOnboarding()
                } else {
                    navigateToMainFlow()
                }
            }.onFailure {
                navigateToMainFlow()
            }
        }
    }

    private fun navigateToMainFlow() {
        sendAction { WelcomeScreenAction.NavigateToMainFlow }
    }

    private fun navigateToOnboarding() {
        sendAction { WelcomeScreenAction.NavigateToOnBoarding }
    }
}