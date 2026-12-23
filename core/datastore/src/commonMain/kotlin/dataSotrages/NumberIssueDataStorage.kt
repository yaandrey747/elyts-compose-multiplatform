package dataSotrages

import kotlinx.coroutines.flow.Flow

interface NumberIssueDataStorage {

    suspend fun saveNumberIssue(number: String)
    fun getNumberIssueFlow(): Flow<String?>
    suspend fun getNumberIssue(): String?
    suspend fun clear()
}