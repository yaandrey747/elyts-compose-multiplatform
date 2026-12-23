package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.CategoryDataStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.runBlocking

internal class CategoryDataStorageImpl(
    private val dataStorage: BaseDataStorage
): CategoryDataStorage {

    companion object {
        private val PREF_NAME = stringPreferencesKey("pref_category_id")
    }

    private val _categoryState = MutableStateFlow<String?>(null)
    override val categoryState = _categoryState.asStateFlow()

    init {
        runBlocking {
            _categoryState.value = getCategoryId()
        }
    }

    override suspend fun saveCategoryId(id: String) {
        _categoryState.value = id
        dataStorage.putString(id, PREF_NAME)
    }

    override suspend fun getCategoryId(): String? {
        return dataStorage.getString(PREF_NAME)
    }
}