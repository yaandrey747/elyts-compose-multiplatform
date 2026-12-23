package elyts.ru.interactor

import BaseResponse
import elyts.ru.models.BrandElement
import elyts.ru.models.BrandFavoriteAction
import elyts.ru.models.BrandItem
import elyts.ru.models.BrandLetter
import elyts.ru.repository.BrandsRepository
import models.TabCategoryItem



internal class BrandsInteractorImpl(
    private val brandsRepository: BrandsRepository
) : BrandsInteractor {
    override suspend fun getCategoryId(): String? {
        return brandsRepository.getCategoryId()
    }

    override suspend fun saveCategory(id: String) {
        runCatching { brandsRepository.saveCategory(id) }
    }

    override suspend fun getTabs(): Result<BaseResponse<List<TabCategoryItem>>> {
        return runCatching { brandsRepository.getTabs() }
    }

    override suspend fun getAllBrands(
        categoryId: String,
        searchKey: String?
    ): Result<BaseResponse<List<BrandItem>>> {
        return runCatching { brandsRepository.getAllBrands(categoryId, searchKey) }
    }

    override suspend fun getPopularBrands(categoryId: String): Result<BaseResponse<List<BrandElement>>> {
        return runCatching { brandsRepository.getPopularBrands(categoryId) }
    }

    override suspend fun getLetters(categoryId: String): Result<BaseResponse<List<BrandLetter>>> {
        return runCatching { brandsRepository.getLetters(categoryId) }
    }

    override suspend fun getFavoriteBrands(): Result<BaseResponse<List<BrandElement>>> {
        return runCatching { brandsRepository.getFavoriteBrands() }
    }

    override suspend fun changeFavorite(
        itemId: String,
        action: BrandFavoriteAction
    ): Result<BaseResponse<Nothing>> {
        return runCatching { brandsRepository.changeFavorite(itemId, action) }
    }
}