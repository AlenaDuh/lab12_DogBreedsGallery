package com.example.dogbreedsgallery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FavoritesScreen(
    state: CatalogState,
    onOpen: (Int) -> Unit,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Берём только породы, которые пользователь отметил звёздочкой.
    val favorites = state.breeds.filter { it.isFavorite }

    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Избранное", style = MaterialTheme.typography.titleLarge)

            TextButton(onClick = onBack) {
                Text("Назад")
            }
        }

        BreedList(
            state = state,
            breeds = favorites,
            emptyMessage = "В избранном пока нет пород",
            onOpen = onOpen,
            onRetry = onRetry,
            modifier = Modifier.weight(1f)
        )
    }
}