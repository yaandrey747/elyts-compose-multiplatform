package dataSotrages

interface InAppReviewDataStorage {

    suspend fun setTimeOut()
    suspend fun isNeedShowDialog(): Boolean
    suspend fun block()
}