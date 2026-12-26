package com.example.dogbreedsgallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.dogbreedsgallery.data.AppDependencies
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Вручную передаём репозиторий в ViewModel.
        val factory = viewModelFactory {
            initializer {
                BreedViewModel(AppDependencies.repository(application))
            }
        }

        setContent {
            DogBreedsGalleryTheme {
                val model: BreedViewModel = viewModel(factory = factory)
                GalleryApp(model)
            }
        }
    }
}

@Composable
private fun GalleryApp(model: BreedViewModel) {
    val state by model.catalog.collectAsStateWithLifecycle()
    val filtered by model.filtered.collectAsStateWithLifecycle()
    val search by model.search.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(model) {
        model.events.collect { message ->
            snackbar.showSnackbar(message)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        CatalogScreen(
            state = state,
            breeds = filtered,
            search = search,
            onSearch = model::searchFor,
            onRefresh = model::refresh,
            onOpen = {},
            onFavorites = null,
            modifier = Modifier.padding(padding)
        )
    }
}