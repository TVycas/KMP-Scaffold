package com.scaffold.data.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

@ContributesTo(AppScope::class)
interface KtorProviders {

    @Provides
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
    }

    @Provides
    @BaseUrl
    fun provideBaseUrl(): String = ""

    @Provides
    @KtorLogLevel
    fun provideLogLevel(): LogLevel = LogLevel.ALL

    @Provides
    fun provideHttpClient(
        @BaseUrl baseUrl: String,
        @KtorLogLevel logLevel: LogLevel,
        json: Json,
    ): HttpClient {
        return HttpClient().config {
            defaultRequest {
                url(baseUrl)
            }

            install(HttpTimeout) {
                connectTimeoutMillis = 15_000
                socketTimeoutMillis = 120_000
                requestTimeoutMillis = 180_000
            }

            install(Logging) {
                level = logLevel
            }

            install(ContentNegotiation) {
                json(
                    contentType = ContentType.Application.Json,
                    json = json
                )
            }
        }
    }
}
