package repository

import BaseResponse
import models.CityItem
import models.TabCategoryItem

interface WelcomeScreenRepository {
    suspend fun saveCategoryId(id: String)
    suspend fun getSelectedCity(): CityItem?
    suspend fun getTabCategoryItems(): BaseResponse<List<TabCategoryItem>>
}