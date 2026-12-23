package elyts.ru.datasource

import BaseResponse
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandElementDto
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItemDto
import elyts.ru.models.BrandLetterDto
import models.response.CatalogItemDto
import models.response.TabCategoryItemDto

internal interface BrandsRemoteDataSource {
    suspend fun getPopularBrands(categoryId: String): BaseResponse<List<BrandElementDto>>
    suspend fun getAllBrands(categoryId: String, searchKey: String?): BaseResponse<List<BrandItemDto>>
    suspend fun getLetters(categoryId: String): BaseResponse<List<BrandLetterDto>>
    suspend fun getTabs(): BaseResponse<List<TabCategoryItemDto>>
    suspend fun getSectionsBrand(brandId: String): BaseResponse<List<CatalogItemDto>>
    suspend fun getSectionsBrandFromId(brandId: String, sectionId: String): BaseResponse<List<CatalogItemDto>>
    suspend fun getFavoriteBrands(): BaseResponse<List<BrandElement>>
    suspend fun changeFavorite(itemId: String, action: BrandFavoriteAction): BaseResponse<Nothing>
}