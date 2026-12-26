package com.example.dogbreedsgallery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dogbreedsgallery.data.BreedEntity

@Composable
fun BreedList(
    state: CatalogState,
    breeds: List<BreedEntity>,
    emptyMessage: String,
    onOpen: (Int) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (breeds.isEmpty()) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    when {
                        state.loading && state.breeds.isEmpty() -> {
                            Text("Загружаем породы…")
                        }

                        state.error != null && state.breeds.isEmpty() -> {
                            Text(state.error)
                            Button(onClick = onRetry) {
                                Text("Повторить")
                            }
                        }

                        else -> Text(emptyMessage)
                    }
                }
            }
        }

        // У каждой карточки свой постоянный номер.
        items(breeds, key = { it.id }) { breed ->
            BreedCard(breed = breed, onOpen = onOpen)
        }
    }
}