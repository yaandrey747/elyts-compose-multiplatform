package repository

import dataSotrages.CategoryDataStorage
import dataSotrages.SelectedCityDataStorage
import dataSotrages.UserUuidStorage
import models.CityItem

internal class SplashRepositoryImpl(
    private val categoryDataStorage: CategoryDataStorage,
    private val userUuidStorage: UserUuidStorage,
    private val selectedCityDataStorage: SelectedCityDataStorage,
) : SplashRepository {
    override suspend fun getCategoryId(): String? {
        return categoryDataStorage.getCategoryId()
    }

    override suspend fun getSelectedCity(): CityItem? {
        return selectedCityDataStorage.getCity()
    }

    override suspend fun getUserUUID() {
        userUuidStorage.getUserUuid()
    }
}