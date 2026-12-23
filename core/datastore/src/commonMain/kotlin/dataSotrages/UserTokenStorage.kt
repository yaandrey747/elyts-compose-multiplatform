package dataSotrages

interface UserTokenStorage {
    suspend fun setUserToken(token: String)
    suspend fun getUserToken(): String?
    suspend fun removeToken()
}