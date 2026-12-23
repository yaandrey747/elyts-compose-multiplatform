package domain.repository

import domain.models.CheckUpdateApp
import domain.models.MainScreenData
import models.TabCategoryItem
import mappers.Mappers
import BaseResponse

interface HomeRepository: Mappers {
    suspend fun getTabCategoryItems(): BaseResponse<List<TabCategoryItem>>
    suspend fun checkUpdateApp(versionApp: String): BaseResponse<CheckUpdateApp?>
    suspend fun getMain(categoryId: String): BaseResponse<MainScreenData>
}