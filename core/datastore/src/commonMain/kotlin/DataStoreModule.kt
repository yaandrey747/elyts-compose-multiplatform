import dataSotrages.AccountsDebugDataStorage
import dataSotrages.CategoryDataStorage
import dataSotrages.InAppReviewDataStorage
import dataSotrages.NumberIssueDataStorage
import dataSotrages.PromoCodeDataStorage
import dataSotrages.SearchHistoryStorage
import dataSotrages.SelectedCityDataStorage
import dataSotrages.UrlDataStorage
import dataSotrages.UserTokenStorage
import dataSotrages.UserUuidStorage
import dataSotrages.UtmDataStorage
import dataSotrages.impl.AccountsDebugDataStorageImpl
import dataSotrages.impl.CategoryDataStorageImpl
import dataSotrages.impl.InAppReviewDataStorageImpl
import dataSotrages.impl.NumberIssueDataStorageImpl
import dataSotrages.impl.PromoCodeDataStorageImpl
import dataSotrages.impl.SearchHistoryStorageImpl
import dataSotrages.impl.SelectedCityDataStorageImpl
import dataSotrages.impl.UrlDataStorageImpl
import dataSotrages.impl.UserTokenStorageImpl
import dataSotrages.impl.UserUuidStorageImpl
import dataSotrages.impl.UtmDataStorageImpl
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataStoreModule = module {
    includes(getDataStoreModule())

    singleOf(::BaseDataStorage)
    singleOf(::AccountsDebugDataStorageImpl) bind AccountsDebugDataStorage::class
    singleOf(::CategoryDataStorageImpl) bind CategoryDataStorage::class
    singleOf(::InAppReviewDataStorageImpl) bind InAppReviewDataStorage::class
    singleOf(::NumberIssueDataStorageImpl) bind NumberIssueDataStorage::class
    singleOf(::PromoCodeDataStorageImpl) bind PromoCodeDataStorage::class
    singleOf(::SearchHistoryStorageImpl) bind SearchHistoryStorage::class
    singleOf(::SelectedCityDataStorageImpl) bind SelectedCityDataStorage::class
    singleOf(::UrlDataStorageImpl) bind UrlDataStorage::class
    singleOf(::UserTokenStorageImpl) bind UserTokenStorage::class
    singleOf(::UtmDataStorageImpl) bind UtmDataStorage::class
    singleOf(::UserUuidStorageImpl) bind UserUuidStorage::class
}

internal expect fun getDataStoreModule(): Module