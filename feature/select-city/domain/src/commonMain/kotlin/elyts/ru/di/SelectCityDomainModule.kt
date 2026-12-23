package elyts.ru.di

import elyts.ru.usecase.GetCityListUseCase
import elyts.ru.usecase.GetTopCitiesListUseCase
import elyts.ru.usecase.impl.GetCityListUseCaseImpl
import elyts.ru.usecase.impl.GetTopCitiesListUseCaseImpl
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val selectCityDomainModule = module {
    singleOf(::GetCityListUseCaseImpl) bind GetCityListUseCase::class
    singleOf(::GetTopCitiesListUseCaseImpl) bind GetTopCitiesListUseCase::class
}