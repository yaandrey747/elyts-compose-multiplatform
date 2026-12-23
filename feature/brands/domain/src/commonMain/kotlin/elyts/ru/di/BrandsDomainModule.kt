package elyts.ru.di

import elyts.ru.interactor.BrandsInteractor
import elyts.ru.interactor.BrandsInteractorImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val brandsDomainModule = module {
    singleOf(::BrandsInteractorImpl) bind BrandsInteractor::class
}