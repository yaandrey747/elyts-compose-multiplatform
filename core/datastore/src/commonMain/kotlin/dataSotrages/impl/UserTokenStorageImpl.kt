package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.UserTokenStorage

internal class UserTokenStorageImpl(
    private val dataStorage: BaseDataStorage
): UserTokenStorage {

    companion object {
        private val PREF_TOKEN = stringPreferencesKey("PREF_TOKEN")
    }

    override suspend fun setUserToken(token: String) {
        dataStorage.putString(token, PREF_TOKEN)
    }

    override suspend fun getUserToken(): String? {
        return dataStorage.getString(PREF_TOKEN)
    }

    override suspend fun removeToken() {
        dataStorage.removeKey(PREF_TOKEN)
    }
}