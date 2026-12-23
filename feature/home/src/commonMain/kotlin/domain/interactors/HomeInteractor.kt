package domain.interactors

import domain.models.CheckUpdateApp
import domain.models.MainScreenData
import models.TabCategoryItem
import BaseResponse

internal interface HomeInteractor {
    suspend fun getTabCategoryItems(): Result<BaseResponse<List<TabCategoryItem>>>
    suspend fun checkUpdateApp(): Result<BaseResponse<CheckUpdateApp?>>
    suspend fun getMain(categoryId: String): Result<BaseResponse<MainScreenData>>
}