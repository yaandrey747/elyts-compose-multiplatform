package data.repository

import data.mappers.main.CheckUpdateAppMapper
import data.mappers.main.MainMapper
import mappers.TabCategoriesListMapper
import domain.datasource.GetCatalogMenuDataSource
import domain.datasource.GetMainDataSource
import domain.datasource.UpdateAppAndroidDataSource
import domain.repository.HomeRepository
import domain.models.CheckUpdateApp
import domain.models.MainScreenData
import models.TabCategoryItem
import BaseResponse

internal class HomeRepositoryImpl(
    private val getCatalogMenuDataSource: GetCatalogMenuDataSource,
    private val getMainDataSource: GetMainDataSource,
    private val updateAppAndroidDataSource: UpdateAppAndroidDataSource,
    private val tabCategoriesListMapper: TabCategoriesListMapper,
    private val checkUpdateAppMapper: CheckUpdateAppMapper,
    private val mainMapper: MainMapper
) : HomeRepository {

    override suspend fun getTabCategoryItems(): BaseResponse<List<TabCategoryItem>> {
        return getCatalogMenuDataSource.getCatalogMenu().run {
            mapResponse(this, tabCategoriesListMapper)
        }
    }

    override suspend fun checkUpdateApp(versionApp: String): BaseResponse<CheckUpdateApp?> {
        return updateAppAndroidDataSource.checkUpdateApp(versionApp).run {
            mapResponse(this, checkUpdateAppMapper)
        }
    }

    override suspend fun getMain(categoryId: String): BaseResponse<MainScreenData> {
        return getMainDataSource.getMain(categoryId).run {
            mapResponse(this, mainMapper)
        }
    }
}
