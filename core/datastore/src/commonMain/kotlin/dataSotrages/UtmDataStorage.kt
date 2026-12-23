package dataSotrages

interface UtmDataStorage {
    suspend fun setUtm(utm: String)
    suspend fun getUtm(): String?
}