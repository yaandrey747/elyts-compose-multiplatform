package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.SearchHistoryStorage

internal class SearchHistoryStorageImpl(
    private val dataStorage: BaseDataStorage
) : SearchHistoryStorage {

    companion object {
        private val PREF_HISTORY = stringPreferencesKey("PREF_HISTORY")
        private const val MAX_VALUE = 20
    }

    override suspend fun addValue(searchKey: String) {
        val mutableSetValues = getListValues()?.toMutableList() ?: mutableListOf()
        when (mutableSetValues.size) {
            MAX_VALUE -> mutableSetValues.add(MAX_VALUE, searchKey.trim())
            else -> mutableSetValues.add(searchKey.trim())
        }
        saveListValues(mutableSetValues.distinct())
    }

    private suspend fun saveListValues(list: List<String>) {
        val value = if (list.size > 1) list.joinToString(",") else list.first()
        dataStorage.putString(value, PREF_HISTORY)
    }

    override suspend fun getListValues(): List<String>? {
        val result = dataStorage.getString(PREF_HISTORY)
        return result?.split(",")
    }
}