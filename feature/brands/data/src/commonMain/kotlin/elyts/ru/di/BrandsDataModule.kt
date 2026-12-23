package elyts.ru.di

import elyts.ru.datasource.BrandsRemoteDataSource
import elyts.ru.datasource.BrandsRemoteDataSourceImpl
import elyts.ru.mappers.BrandElementMapper
import elyts.ru.mappers.BrandFavoriteItemMapper
import elyts.ru.mappers.BrandFavoriteListItemMapper
import elyts.ru.mappers.BrandItemMapper
import elyts.ru.mappers.BrandLetterMapper
import elyts.ru.repository.BrandsRepository
import elyts.ru.repository.BrandsRepositoryImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val brandsDataModule = module {
    singleOf(::BrandsRemoteDataSourceImpl) bind BrandsRemoteDataSource::class
    singleOf(::BrandsRepositoryImpl) bind BrandsRepository::class

    singleOf(::BrandElementMapper)
    singleOf(::BrandItemMapper)
    singleOf(::BrandLetterMapper)
    singleOf(::BrandFavoriteListItemMapper)
    singleOf(::BrandFavoriteItemMapper)
}