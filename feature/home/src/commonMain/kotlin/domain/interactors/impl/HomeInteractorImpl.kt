package domain.interactors.impl

import domain.interactors.HomeInteractor
import domain.repository.HomeRepository
import domain.models.CheckUpdateApp
import domain.models.MainScreenData
import models.TabCategoryItem
import BaseResponse

internal class HomeInteractorImpl(
    private val homeRepository: HomeRepository
): HomeInteractor {

    override suspend fun getTabCategoryItems(): Result<BaseResponse<List<TabCategoryItem>>> {
        return runCatching { homeRepository.getTabCategoryItems() }
    }

    override suspend fun checkUpdateApp(): Result<BaseResponse<CheckUpdateApp?>> {
        return runCatching { homeRepository.checkUpdateApp("4.1.0") }
    }

    override suspend fun getMain(categoryId: String): Result<BaseResponse<MainScreenData>> {
        return runCatching { homeRepository.getMain(categoryId) }
    }
}