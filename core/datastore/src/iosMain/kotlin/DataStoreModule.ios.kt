import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import org.koin.dsl.module

internal actual fun getDataStoreModule() = module {
    single<DataStore<Preferences>> { createDataStoreIos() }
}