package dataSotrages.impl

import BaseDataStorage
import Const
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.UrlDataStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import shared.isDebugBuild

internal class UrlDataStorageImpl(private val dataStorage: BaseDataStorage): UrlDataStorage {

    companion object {
        private val PREF_BASE_URL = stringPreferencesKey("PREF_BASE_URL")
    }

    override suspend fun getUrl(): String {
        val url = dataStorage.getString(PREF_BASE_URL)
        return when {
            isDebugBuild() && url.isNullOrEmpty() -> {
                val newUrl = Const.BASE_DEV_API_URL
                setNewUrl(newUrl)
                newUrl
            }

            !isDebugBuild() && url.isNullOrEmpty() -> {
                val newUrl = Const.BASE_API_URL
                setNewUrl(newUrl)
                newUrl
            }

            !url.isNullOrEmpty() -> url
            else -> Const.BASE_DEV_API_URL
        }
    }

    override fun getUrlFlow(): Flow<String> {
        return dataStorage.dataStore.data.filter { it.contains(PREF_BASE_URL) }
            .map { it[PREF_BASE_URL] ?: Const.BASE_DEV_API_URL }
    }

    override suspend fun setNewUrl(url: String) = dataStorage.putString(url, PREF_BASE_URL)
}