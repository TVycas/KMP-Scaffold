package com.scaffold.data.di

import androidx.lifecycle.ViewModelProvider
import com.scaffold.data.api.PlaceholderApi
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import io.ktor.client.HttpClient

@DependencyGraph(AppScope::class)
interface AppGraph : KtorProviders {
    val httpClient: HttpClient

    val placeholderApi: PlaceholderApi

    val viewModelFactory: ViewModelProvider.Factory
}
