package interactor

import BaseResponse
import models.TabCategoryItem

interface WelcomeScreenInteractor {
    suspend fun saveCategoryId(id: String)
    suspend fun getTabCategoryItems(): Result<BaseResponse<List<TabCategoryItem>>>
    suspend fun isEmptySelectedCity(): Boolean
}