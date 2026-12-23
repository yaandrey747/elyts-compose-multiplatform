package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.NumberIssueDataStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

internal class NumberIssueDataStorageImpl(
    private val dataStorage: BaseDataStorage,
): NumberIssueDataStorage {
    private val prefName = stringPreferencesKey("elyts_number_issue_pref")

    override suspend fun saveNumberIssue(number: String) {
        dataStorage.putString(number, prefName)
    }

    override fun getNumberIssueFlow(): Flow<String?> =
        dataStorage.dataStore.data.filter { it.contains(prefName) }.map { it[prefName] }

    override suspend fun getNumberIssue(): String? = dataStorage.getString(prefName)

    override suspend fun clear() = dataStorage.removeKey(prefName)
}