package dataSotrages

interface AccountsDebugDataStorage {
    suspend fun getAccounts(): List<Pair<String, String>>
    suspend fun saveAccount(login: String, password: String)
    suspend fun saveAccounts(list: List<Pair<String, String>>)
    suspend fun deleteAccounts()
}