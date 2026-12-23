package ktor
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.client.plugins.api.Send
private val OfflineOnly = createClientPlugin("OfflineOnly") {
    on(Send) { error("Offline demo: network access disabled") }
}
class KtorClientFactory {
    fun create(engine: HttpClientEngine) = HttpClient(engine) { install(OfflineOnly) }
}
