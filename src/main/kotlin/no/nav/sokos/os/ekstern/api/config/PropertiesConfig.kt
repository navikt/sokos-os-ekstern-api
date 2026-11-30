package no.nav.sokos.os.ekstern.api.config

import kotlinx.serialization.Serializable

import io.ktor.server.config.ApplicationConfig
import io.ktor.server.config.getAs

object PropertiesConfig {
    lateinit var config: ApplicationConfig
        private set

    val configuration by lazy {
        config.property("configuration").getAs<Configuration>()
    }

    val azureAdProperties by lazy {
        config.property("azureAdProperties").getAs<AzureAdProperties>()
    }

    val osConfiguration by lazy {
        config.property("osConfiguration").getAs<OsConfiguration>()
    }

    fun load(applicationConfig: ApplicationConfig) {
        if (!::config.isInitialized) {
            config = applicationConfig
        }
    }
}

fun loadConfig(): ApplicationConfig = ApplicationConfig("application.conf")

@Serializable
data class Configuration(
    val naisAppName: String,
    val useAuthentication: Boolean,
)

@Serializable
data class AzureAdProperties(
    val clientId: String,
    val wellKnownUrl: String,
)

@Serializable
data class OsConfiguration(
    val endpointUrl: String,
    val trustStore: String,
    val trustStorePassword: String,
)
