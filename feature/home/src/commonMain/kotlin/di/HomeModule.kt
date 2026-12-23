package di

import com.composegears.tiamat.koin.tiamatViewModelOf
import data.datasource.GetCatalogMenuDataSourceImpl
import data.datasource.GetMainDataSourceImpl
import data.datasource.UpdateAppAndroidDataSourceImpl
import data.mappers.main.BannerMapper
import data.mappers.main.CheckUpdateAppMapper
import data.mappers.main.MainMapper
import data.repository.HomeRepositoryImpl
import domain.datasource.GetCatalogMenuDataSource
import domain.datasource.GetMainDataSource
import domain.datasource.UpdateAppAndroidDataSource
import domain.interactors.HomeInteractor
import domain.interactors.impl.HomeInteractorImpl
import domain.repository.HomeRepository
import mappers.TabCategoriesListMapper
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import presentation.HomeScreenViewModel

val homeModule = module {
    singleOf(::UpdateAppAndroidDataSourceImpl) bind UpdateAppAndroidDataSource::class
    singleOf(::GetMainDataSourceImpl) bind GetMainDataSource::class
    singleOf(::GetCatalogMenuDataSourceImpl) bind GetCatalogMenuDataSource::class

    singleOf(::HomeRepositoryImpl) bind HomeRepository::class
    singleOf(::HomeInteractorImpl) bind HomeInteractor::class

    singleOf(::TabCategoriesListMapper)
    singleOf(::CheckUpdateAppMapper)
    singleOf(::BannerMapper)
    singleOf(::MainMapper)

    tiamatViewModelOf(::HomeScreenViewModel)
}