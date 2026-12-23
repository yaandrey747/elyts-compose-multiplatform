package elyts.ru

import android.app.Application
import elyts.ru.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()

        initKoin()
        initMyTracker()
        initAppMetrica()
        initMindBox()
    }

    private fun initKoin() {
        startKoin {
            androidContext(this@MyApp)
            androidLogger()
            modules(appModule)
        }
    }

    private fun initMyTracker() {

    }

    private fun initAppMetrica() {

    }

    private fun initMindBox() {

    }
}