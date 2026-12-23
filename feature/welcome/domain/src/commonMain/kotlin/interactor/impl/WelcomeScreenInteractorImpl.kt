package interactor.impl

import BaseResponse
import interactor.WelcomeScreenInteractor
import models.TabCategoryItem
import repository.WelcomeScreenRepository

internal class WelcomeScreenInteractorImpl(
    private val repository: WelcomeScreenRepository
): WelcomeScreenInteractor {
    override suspend fun saveCategoryId(id: String) {
        repository.saveCategoryId(id)
    }

    override suspend fun getTabCategoryItems(): Result<BaseResponse<List<TabCategoryItem>>> {
        return runCatching { repository.getTabCategoryItems() }
    }

    override suspend fun isEmptySelectedCity(): Boolean {
        return repository.getSelectedCity() == null
    }
}