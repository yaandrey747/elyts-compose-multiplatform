import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer

internal class BaseDataStorage(
    private val coroutineDispatcher: CoroutineDispatcher,
    val dataStore: DataStore<Preferences>
) {
    fun <T> dataFlow(preferencesKey: Preferences.Key<T>) =
        dataStore.data.filter { it.contains(preferencesKey) }.map { it[preferencesKey] }

    suspend fun getString(preferencesKey: Preferences.Key<String>): String? {
        return dataStore.data
            .map { preferences -> preferences[preferencesKey] }
            .firstOrNull()
    }

    suspend fun putString(value: String, preferencesKey: Preferences.Key<String>) {
        withContext(coroutineDispatcher) {
            dataStore.edit { preferences ->
                preferences[preferencesKey] = value
            }
        }
    }

    suspend fun getInt(preferencesKey: Preferences.Key<Int>): Int? {
        return withContext(coroutineDispatcher) {
            dataStore.data
                .map { preferences -> preferences[preferencesKey] }
                .firstOrNull()
        }
    }

    suspend fun putInt(value: Int, preferencesKey: Preferences.Key<Int>) {
        withContext(coroutineDispatcher) {
            dataStore.edit { preferences ->
                preferences[preferencesKey] = value
            }
        }
    }

    suspend fun getBoolean(preferencesKey: Preferences.Key<Boolean>): Boolean? {
        return withContext(coroutineDispatcher) {
            dataStore.data
                .map { preferences -> preferences[preferencesKey] }
                .firstOrNull()
        }
    }

    suspend fun putBoolean(value: Boolean, preferencesKey: Preferences.Key<Boolean>) {
        withContext(coroutineDispatcher) {
            dataStore.edit { preferences ->
                preferences[preferencesKey] = value
            }
        }
    }

    suspend fun putLong(value: Long, preferencesKey: Preferences.Key<Long>) {
        withContext(coroutineDispatcher) {
            dataStore.edit { preferences ->
                preferences[preferencesKey] = value
            }
        }
    }

    suspend fun getLong(preferencesKey: Preferences.Key<Long>): Long? {
        return withContext(coroutineDispatcher) {
            dataStore.data
                .map { preferences -> preferences[preferencesKey] }
                .firstOrNull()
        }
    }

    suspend fun clearAll() {
        withContext(coroutineDispatcher) {
            dataStore.edit { it.clear() }
        }
    }

    @OptIn(InternalSerializationApi::class)
    inline fun <reified T : KSerializer<T>> serializeToString(value: T): String {
        val json = Json { encodeDefaults = true }
        return json.encodeToString(T::class.serializer(), value)
    }

    @OptIn(InternalSerializationApi::class)
    inline fun <reified T : KSerializer<T>> deserializeFromString(jsonString: String): T {
        return Json.decodeFromString(T::class.serializer(), jsonString)
    }

    suspend fun <Type> removeKey(key: Preferences.Key<Type>) {
        withContext(coroutineDispatcher) {
            dataStore.edit { it.remove(key) }
        }
    }
}