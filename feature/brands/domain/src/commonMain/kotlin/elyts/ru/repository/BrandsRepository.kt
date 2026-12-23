package elyts.ru.repository

import BaseResponse
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItem
import elyts.ru.models.BrandLetter
import models.CatalogItem
import models.TabCategoryItem

interface BrandsRepository {
    suspend fun getCategoryId(): String?
    suspend fun saveCategory(id: String)
    suspend fun getTabs(): BaseResponse<List<TabCategoryItem>>
    suspend fun getPopularBrands(categoryId: String): BaseResponse<List<BrandElement>>
    suspend fun getAllBrands(categoryId: String, searchKey: String?): BaseResponse<List<BrandItem>>
    suspend fun getLetters(categoryId: String): BaseResponse<List<BrandLetter>>
    suspend fun getSectionsBrand(brandId: String): BaseResponse<List<CatalogItem>>
    suspend fun getSectionsBrandFromId(brandId: String, sectionId: String): BaseResponse<List<CatalogItem>>
    suspend fun getFavoriteBrands(): BaseResponse<List<BrandElement>>
    suspend fun changeFavorite(itemId: String, action: BrandFavoriteAction): BaseResponse<Nothing>
}