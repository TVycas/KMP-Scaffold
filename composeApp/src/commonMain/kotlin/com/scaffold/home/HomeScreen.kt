package com.scaffold.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.scaffold.data.api.PlaceholderApi
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
) {
    Scaffold { paddingValues ->
        Text(
            "Home Screen",
            Modifier.padding(paddingValues),
        )
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    HomeScreen(
        viewModel = HomeViewModel(
            api = object : PlaceholderApi {
                override suspend fun testCall() {}
            }
        ),
    )
}