package dataSotrages

import kotlinx.coroutines.flow.Flow
import models.CityItem

interface SelectedCityDataStorage {

    suspend fun saveCity(item: CityItem)
    suspend fun getCity(): CityItem?
    fun getCityFlow(): Flow<CityItem?>
}