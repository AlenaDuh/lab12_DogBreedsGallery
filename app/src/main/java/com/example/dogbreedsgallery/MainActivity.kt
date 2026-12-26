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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.dogbreedsgallery.data.AppDependencies
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme
import kotlinx.serialization.Serializable

// Ключи трёх экранов. Для деталей передаём номер породы.
@Serializable
data object Catalog : NavKey

@Serializable
data object Favorites : NavKey

@Serializable
data class Details(val id: Int) : NavKey

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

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

    // История переходов начинается с каталога.
    val backStack = rememberNavBackStack(Catalog)

    val goBack: () -> Unit = {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    // Показываем разовые сообщения из SharedFlow.
    LaunchedEffect(model) {
        model.events.collect { message ->
            snackbar.showSnackbar(message)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        NavDisplay(
            modifier = Modifier.padding(padding),
            backStack = backStack,
            onBack = goBack,
            entryProvider = entryProvider {
                entry<Catalog> {
                    CatalogScreen(
                        state = state,
                        breeds = filtered,
                        search = search,
                        onSearch = model::searchFor,
                        onRefresh = model::refresh,
                        onOpen = { id -> backStack.add(Details(id)) },
                        onFavorites = { backStack.add(Favorites) }
                    )
                }

                entry<Favorites> {
                    FavoritesScreen(
                        state = state,
                        onOpen = { id -> backStack.add(Details(id)) },
                        onBack = goBack,
                        onRetry = model::refresh
                    )
                }

                entry<Details> { key ->
                    // По номеру из ключа находим актуальную запись в Room.
                    val breed = state.breeds.firstOrNull { it.id == key.id }

                    if (breed != null) {
                        DetailsScreen(
                            breed = breed,
                            model = model,
                            onBack = goBack
                        )
                    } else {
                        Text(
                            if (state.loading) "Загрузка…"
                            else "Порода недоступна"
                        )
                    }
                }
            }
        )
    }
}