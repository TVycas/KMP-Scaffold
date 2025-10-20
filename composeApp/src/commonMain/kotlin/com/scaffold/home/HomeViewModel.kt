package com.scaffold.home

import androidx.lifecycle.ViewModel
import com.scaffold.data.api.PlaceholderApi
import com.scaffold.data.di.ViewModelKey
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject

@ContributesIntoMap(AppScope::class)
@ViewModelKey(HomeViewModel::class)
@Inject
class HomeViewModel(
    private val api: PlaceholderApi
) : ViewModel()