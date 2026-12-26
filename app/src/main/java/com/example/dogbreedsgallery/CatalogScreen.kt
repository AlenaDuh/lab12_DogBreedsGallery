package com.example.dogbreedsgallery

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dogbreedsgallery.data.BreedEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    state: CatalogState,
    breeds: List<BreedEntity>,
    search: String,
    onSearch: (String) -> Unit,
    onRefresh: () -> Unit,
    onOpen: (Int) -> Unit,
    onFavorites: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Породы собак", style = MaterialTheme.typography.titleLarge)

            if (onFavorites != null) {
                TextButton(onClick = onFavorites) {
                    Text("Избранное")
                }
            }
        }

        OutlinedTextField(
            value = search,
            onValueChange = onSearch,
            label = { Text("Поиск по названию") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // При ошибке сети показываем предупреждение над сохранённым списком.
        AnimatedVisibility(state.error != null && state.breeds.isNotEmpty()) {
            Text(
                text = "Показаны сохранённые данные. ${state.error.orEmpty()}",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        // Потяни список вниз, чтобы запросить новые данные.
        PullToRefreshBox(
            isRefreshing = state.loading,
            onRefresh = onRefresh,
            modifier = Modifier.weight(1f)
        ) {
            BreedList(
                state = state,
                breeds = breeds,
                emptyMessage = if (search.isBlank()) {
                    "Список пород пуст"
                } else {
                    "По этому названию ничего не найдено"
                },
                onOpen = onOpen,
                onRetry = onRefresh
            )
        }
    }
}