package com.scaffold.data.api


import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import io.ktor.client.HttpClient
import kotlinx.coroutines.delay

@ContributesBinding(AppScope::class)
@Inject
class PlaceholderApiImpl(
    private val ktorClient: HttpClient
) : PlaceholderApi {

    override suspend fun testCall() {
        delay(1000L)
        return
    }
}
