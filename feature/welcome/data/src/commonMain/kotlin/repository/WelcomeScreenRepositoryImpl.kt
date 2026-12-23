package repository

import BaseResponse
import dataSotrages.CategoryDataStorage
import dataSotrages.SelectedCityDataStorage
import datasource.GetCatalogMenuDataSource
import mappers.Mappers
import mappers.TabCategoriesListMapper
import models.CityItem
import models.TabCategoryItem

internal class WelcomeScreenRepositoryImpl(
    private val categoryDataStorage: CategoryDataStorage,
    private val getCatalogMenuDataSource: GetCatalogMenuDataSource,
    private val selectedCityDataStorage: SelectedCityDataStorage,
    private val tabCategoriesListMapper: TabCategoriesListMapper,
): WelcomeScreenRepository, Mappers {

    override suspend fun saveCategoryId(id: String) {
        categoryDataStorage.saveCategoryId(id)
    }

    override suspend fun getSelectedCity(): CityItem? {
        return selectedCityDataStorage.getCity()
    }

    override suspend fun getTabCategoryItems(): BaseResponse<List<TabCategoryItem>> {
        return getCatalogMenuDataSource.getCatalogMenu().run {
            mapResponse(this, tabCategoriesListMapper)
        }
    }
}