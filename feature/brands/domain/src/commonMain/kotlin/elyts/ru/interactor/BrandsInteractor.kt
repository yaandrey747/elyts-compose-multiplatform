package elyts.ru.interactor

import BaseResponse
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItem
import elyts.ru.models.BrandLetter
import models.TabCategoryItem


interface BrandsInteractor {
    suspend fun getCategoryId(): String?
    suspend fun saveCategory(id: String)
    suspend fun getTabs(): Result<BaseResponse<List<TabCategoryItem>>>
    suspend fun getAllBrands(categoryId: String, searchKey: String?,): Result<BaseResponse<List<BrandItem>>>
    suspend fun getPopularBrands(categoryId: String): Result<BaseResponse<List<BrandElement>>>
    suspend fun getLetters(categoryId: String): Result<BaseResponse<List<BrandLetter>>>
    suspend fun getFavoriteBrands(): Result<BaseResponse<List<BrandElement>>>
    suspend fun changeFavorite(itemId: String, action: BrandFavoriteAction): Result<BaseResponse<Nothing>>
}