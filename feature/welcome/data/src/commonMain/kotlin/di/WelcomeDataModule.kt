package di

import datasource.GetCatalogMenuDataSource
import datasource.GetCatalogMenuDataSourceImpl
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import repository.WelcomeScreenRepository
import repository.WelcomeScreenRepositoryImpl

val welcomeDataModule = module {
    factoryOf(::GetCatalogMenuDataSourceImpl) bind GetCatalogMenuDataSource::class
    factoryOf(::WelcomeScreenRepositoryImpl) bind WelcomeScreenRepository::class
}