package dataSotrages

import kotlinx.coroutines.flow.Flow

interface UrlDataStorage {

    suspend fun getUrl(): String
    fun getUrlFlow(): Flow<String>
    suspend fun setNewUrl(url: String)
}