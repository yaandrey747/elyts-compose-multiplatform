package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.UserUuidStorage
import shared.randomUUID

internal class UserUuidStorageImpl(
    private val dataStorage: BaseDataStorage
): UserUuidStorage {

    companion object {
        private val PREF_UUID = stringPreferencesKey("PREF_UUID")
    }

    override suspend fun setUserUuid(uuid: String) {
        dataStorage.putString(uuid, PREF_UUID)
    }

    override suspend fun getUserUuid(): String {
        val result = dataStorage.getString(PREF_UUID)
        if (result.isNullOrEmpty()) {
            setUserUuid(randomUUID())
        }
        return dataStorage.getString(PREF_UUID) ?: ""
    }
}