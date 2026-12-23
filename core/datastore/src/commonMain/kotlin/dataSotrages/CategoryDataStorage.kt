package dataSotrages

import kotlinx.coroutines.flow.StateFlow

interface CategoryDataStorage {
    val categoryState: StateFlow<String?>

    suspend fun saveCategoryId(id: String)
    suspend fun getCategoryId(): String?
}