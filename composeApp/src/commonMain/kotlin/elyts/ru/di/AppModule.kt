package elyts.ru.di

import dataStoreModule
import di.composeModule
import di.dataMappersModule
import di.homeModule
import di.networkModule
import di.productDetailDomainModule
import di.productDetailDataModule
import di.productDetailPresentationModule
import di.splashDataModule
import di.splashDomainModule
import di.splashPresentationModule
import di.welcomeDataModule
import di.welcomeScreenDomainModule
import di.welcomeScreenPresentationModule
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.dsl.module

val appModule = module {
    includes(
        homeModule,
        dataMappersModule,
        dataStoreModule,
        networkModule,

        productDetailPresentationModule,
        productDetailDomainModule,
        productDetailDataModule,

        splashPresentationModule,
        splashDomainModule,
        splashDataModule,
        onBoardingPresentationModule,
        welcomeScreenPresentationModule,
        welcomeScreenDomainModule,
        welcomeDataModule,

        brandsDataModule,
        brandsDomainModule,
        brandsPresentationModule,

        selectCityDataModule,
        selectCityDomainModule,
        selectCityPresentationModule,

        composeModule,

    )

    single<CoroutineDispatcher> { Dispatchers.IO }
}