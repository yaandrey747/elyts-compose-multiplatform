package elyts.ru.datasource

import BaseResponse
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandElementDto
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItemDto
import elyts.ru.models.BrandLetterDto
import io.ktor.client.HttpClient
import models.response.CatalogItemDto
import models.response.TabCategoryItemDto

internal class BrandsRemoteDataSourceImpl(
    private val httpClient: HttpClient,
//    private val favoriteApi: FavoritesApi,
) : BrandsRemoteDataSource {

override suspend fun getPopularBrands(categoryId: String): BaseResponse<List<BrandElementDto>> {
        return BaseResponse(status = true, result = listOf(BrandElementDto("demo-brand","Studio",null), BrandElementDto("demo-brand-2","Nord",null)))
    }

    override suspend fun getAllBrands(
        categoryId: String,
        searchKey: String?
    ): BaseResponse<List<BrandItemDto>> {
        return BaseResponse(status = true, result = listOf(BrandItemDto("S",listOf(BrandElementDto("demo-brand","Studio",null))), BrandItemDto("N",listOf(BrandElementDto("demo-brand-2","Nord",null)))))
    }

    override suspend fun getLetters(categoryId: String): BaseResponse<List<BrandLetterDto>> {
        return BaseResponse(status = true, result = listOf(BrandLetterDto("S"),BrandLetterDto("N")))
    }

    override suspend fun getTabs(): BaseResponse<List<TabCategoryItemDto>> {
        return BaseResponse(status = true, result = listOf(TabCategoryItemDto("women","Женское"), TabCategoryItemDto("men","Мужское")))
    }

    override suspend fun getSectionsBrand(brandId: String): BaseResponse<List<CatalogItemDto>> {
        return BaseResponse(status = true, result = emptyList())
    }

    override suspend fun getSectionsBrandFromId(
        brandId: String,
        sectionId: String
    ): BaseResponse<List<CatalogItemDto>> {
        return BaseResponse(status = true, result = emptyList())
    }

    override suspend fun getFavoriteBrands(): BaseResponse<List<BrandElement>> {
        return BaseResponse(status = true, result = emptyList())
    }

    override suspend fun changeFavorite(
        itemId: String,
        action: BrandFavoriteAction
    ): BaseResponse<Nothing> {
//        return favoriteApi.changeFavoriteBrand(
//            request = ChangeFavoriteBrandRequest(itemId, action)
//        )
        return BaseResponse(status = true)
    }
}