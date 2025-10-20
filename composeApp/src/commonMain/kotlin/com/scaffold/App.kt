package com.scaffold

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.scaffold.data.di.AppGraph
import com.scaffold.home.HomeScreen
import com.scaffold.home.HomeScreenRoute
import com.scaffold.home.HomeViewModel
import dev.zacsweers.metro.createGraph
import org.jetbrains.compose.ui.tooling.preview.Preview


val LocalAppGraph = compositionLocalOf<AppGraph> {
    error("AppGraph not provided")
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        val graph = remember { createGraph<AppGraph>() }
        val navController = rememberNavController()

        CompositionLocalProvider(LocalAppGraph provides graph) {
            NavHost(
                navController = navController,
                startDestination = HomeScreenRoute
            ) {
                composable<HomeScreenRoute> { entry ->
                    val viewModel = viewModel<HomeViewModel>(
                        viewModelStoreOwner = entry,
                        factory = graph.viewModelFactory
                    )
                    HomeScreen(viewModel)
                }
            }
        }
    }
}