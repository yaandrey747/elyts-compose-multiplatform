package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.SelectedCityDataStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import models.CityItem

internal class SelectedCityDataStorageImpl(
    private val dataStorage: BaseDataStorage
): SelectedCityDataStorage {
    private val prefNameCityId = stringPreferencesKey("elyts_selected_city_id")
    private val prefNameCityName = stringPreferencesKey("elyts_selected_city_name_city")
    private val prefNameCityRegion = stringPreferencesKey("elyts_selected_city_name_region")

    override suspend fun saveCity(item: CityItem) {
        dataStorage.putString(item.id, prefNameCityId)
        dataStorage.putString(item.title, prefNameCityName)
        dataStorage.putString(item.region, prefNameCityRegion)
    }

    override suspend fun getCity(): CityItem? {
        val id = dataStorage.getString(prefNameCityId) ?: return null
        val title = dataStorage.getString(prefNameCityName) ?: return null
        val region = dataStorage.getString(prefNameCityRegion) ?: return null
        return CityItem(id, title, region)
    }

    override fun getCityFlow(): Flow<CityItem?> {
        return dataStorage.dataStore.data.filter { preferences ->
            preferences.contains(prefNameCityId) && preferences.contains(prefNameCityName) && preferences.contains(prefNameCityRegion)
        }.map { prefs ->
            val id = prefs[prefNameCityId]
            val title = prefs[prefNameCityName]
            val region = prefs[prefNameCityRegion]

            if (id.isNullOrBlank() || title.isNullOrBlank() || region.isNullOrBlank()) {
                null
            } else {
                CityItem(
                    id = id,
                    title = title,
                    region = region
                )
            }
        }
    }
}