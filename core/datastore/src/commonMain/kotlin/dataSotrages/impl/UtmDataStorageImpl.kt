package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.UtmDataStorage

internal class UtmDataStorageImpl(
    private val dataStorage: BaseDataStorage
): UtmDataStorage {
    companion object {
        private val PREF_UTM = stringPreferencesKey("PREF_UTM")
    }

    override suspend fun setUtm(utm: String) {
        dataStorage.putString(utm, PREF_UTM)
    }

    override suspend fun getUtm(): String? {
        return dataStorage.getString(PREF_UTM)
    }
}