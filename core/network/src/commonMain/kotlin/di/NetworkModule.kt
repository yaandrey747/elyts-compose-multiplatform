package di

import io.ktor.client.HttpClient
import ktor.HttpEngineFactory
import ktor.KtorClientFactory
import org.koin.dsl.module

val networkModule = module {
    single<HttpClient> {
        KtorClientFactory().create(
            HttpEngineFactory().createEngine().create()
        )
    }
}