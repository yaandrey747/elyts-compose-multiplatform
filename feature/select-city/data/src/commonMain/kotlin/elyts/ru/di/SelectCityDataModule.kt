package elyts.ru.di

import elyts.ru.datasource.GetCityDataSource
import elyts.ru.datasource.GetTopCitiesDataSource
import elyts.ru.mappers.CityMapper
import elyts.ru.repository.CityRepository
import elyts.ru.repository.CityRepositoryImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val selectCityDataModule = module {
    singleOf(::GetCityDataSource)
    singleOf(::GetTopCitiesDataSource)
    singleOf(::CityMapper)
    singleOf(::CityRepositoryImpl) bind CityRepository::class
}