package elyts.ru.repository

import BaseResponse
import dataSotrages.CategoryDataStorage
import elyts.ru.datasource.BrandsRemoteDataSource
import elyts.ru.mappers.BrandElementMapper
import elyts.ru.mappers.BrandFavoriteListItemMapper
import elyts.ru.mappers.BrandItemMapper
import elyts.ru.mappers.BrandLetterMapper
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItem
import elyts.ru.models.BrandLetter
import mappers.Mappers
import mappers.TabCategoriesListMapper
import mappers.product.CatalogItemListMapper
import models.CatalogItem
import models.TabCategoryItem

internal class BrandsRepositoryImpl(
    private val categoryDataStorage: CategoryDataStorage,
    private val brandsRemoteDataSource: BrandsRemoteDataSource,
    private val brandItemMapper: BrandItemMapper,
    private val brandElementMapper: BrandElementMapper,
    private val brandLetterMapper: BrandLetterMapper,
    private val tabCategoriesListMapper: TabCategoriesListMapper,
    private val catalogItemListMapper: CatalogItemListMapper,
    private val brandFavoriteListItemMapper: BrandFavoriteListItemMapper
): BrandsRepository, Mappers {
    override suspend fun getCategoryId(): String? {
        return categoryDataStorage.getCategoryId()
    }

    override suspend fun saveCategory(id: String) {
        categoryDataStorage.saveCategoryId(id)
    }

    override suspend fun getTabs(): BaseResponse<List<TabCategoryItem>> {
        return brandsRemoteDataSource.getTabs().run {
            mapResponse(this, tabCategoriesListMapper)
        }
    }

    override suspend fun getPopularBrands(categoryId: String): BaseResponse<List<BrandElement>> {
        return brandsRemoteDataSource.getPopularBrands(categoryId).run {
            mapResponseList(this, brandElementMapper)
        }
    }

    override suspend fun getAllBrands(
        categoryId: String,
        searchKey: String?
    ): BaseResponse<List<BrandItem>> {
        return brandsRemoteDataSource.getAllBrands(categoryId, searchKey).run {
            mapResponseList(this, brandItemMapper)
        }
    }

    override suspend fun getLetters(categoryId: String): BaseResponse<List<BrandLetter>> {
        return brandsRemoteDataSource.getLetters(categoryId).run {
            mapResponseList(this, brandLetterMapper)
        }
    }

    override suspend fun getSectionsBrand(brandId: String): BaseResponse<List<CatalogItem>> {
        return brandsRemoteDataSource.getSectionsBrand(brandId).run {
            mapResponse(this, catalogItemListMapper)
        }
    }

    override suspend fun getSectionsBrandFromId(
        brandId: String,
        sectionId: String
    ): BaseResponse<List<CatalogItem>> {
        return brandsRemoteDataSource.getSectionsBrandFromId(brandId, sectionId).run {
            mapResponse(this, catalogItemListMapper)
        }
    }

    override suspend fun getFavoriteBrands(): BaseResponse<List<BrandElement>> {
        return BaseResponse()
    }

    override suspend fun changeFavorite(
        itemId: String,
        action: BrandFavoriteAction
    ): BaseResponse<Nothing> {
        TODO("Not yet implemented")
    }
}