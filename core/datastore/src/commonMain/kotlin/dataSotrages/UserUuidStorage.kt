package dataSotrages

interface UserUuidStorage {
    suspend fun setUserUuid(uuid: String)
    suspend fun getUserUuid(): String
}