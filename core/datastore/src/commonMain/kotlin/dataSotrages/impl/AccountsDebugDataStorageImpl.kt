package dataSotrages.impl

import BaseDataStorage
import Const
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.AccountsDebugDataStorage
import kotlinx.coroutines.runBlocking

internal class AccountsDebugDataStorageImpl(
    private val dataStorage: BaseDataStorage,
    private val urlDataStorage: UrlDataStorageImpl
): AccountsDebugDataStorage {
    companion object {
        private const val PREF_NAME_PROD = "PREF_SAVE_ACCOUNT_PROD"
        private const val PREF_NAME_DEV = "PREF_SAVE_ACCOUNT_DEV"
        private const val SEPARATOR_FIRST: String = ":"
        private const val SEPARATOR_SECOND: String = ","
    }

    private val prefName: Preferences.Key<String>
        get() {
            return when (runBlocking { urlDataStorage.getUrl() }) {
                Const.BASE_API_URL -> stringPreferencesKey(PREF_NAME_PROD)
                else -> stringPreferencesKey(PREF_NAME_DEV)
            }
        }

    override suspend fun getAccounts(): List<Pair<String, String>> {
        val response = dataStorage.getString(prefName)
        if (response.isNullOrEmpty()) return emptyList()
        val newList = mutableListOf<Pair<String, String>>()
        val listAccounts = response.split(SEPARATOR_SECOND)
        listAccounts.forEach { data ->
            val account = data.split(SEPARATOR_FIRST)
            newList.add(account.first() to account.last())
        }
        return newList.filter { it.first.isNotEmpty() && it.second.isNotEmpty() }
    }

    override suspend fun saveAccount(login: String, password: String) {
        val response = dataStorage.getString(prefName)
        val result = if (response.isNullOrEmpty()) {
            login + SEPARATOR_FIRST + password
        } else {
            response + SEPARATOR_SECOND + login + SEPARATOR_FIRST + password
        }
        dataStorage.putString(result, prefName)
    }

    override suspend fun saveAccounts(list: List<Pair<String, String>>) {
        dataStorage.removeKey(prefName)
        list.joinToString(SEPARATOR_SECOND) {
            it.first + SEPARATOR_FIRST + it.second
        }.let { dataStorage.putString(it, prefName) }
    }

    override suspend fun deleteAccounts() {
        dataStorage.removeKey(prefName)
    }
}