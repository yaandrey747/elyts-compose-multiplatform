package dataSotrages

interface SearchHistoryStorage {
    suspend fun addValue(searchKey: String)
    suspend fun getListValues(): List<String>?
}