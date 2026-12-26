package com.example.dogbreedsgallery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dogbreedsgallery.data.BreedEntity

@Composable
fun DetailsScreen(
    breed: BreedEntity,
    model: BreedViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) {
                Text("Назад")
            }

            Text(
                text = breed.name,
                style = MaterialTheme.typography.headlineSmall
            )
        }

        PhotoGallery(breed = breed, model = model)

        // Надпись меняется после обновления отметки в Room.
        Button(onClick = { model.toggleFavorite(breed) }) {
            Text(
                if (breed.isFavorite) {
                    "Удалить из избранного"
                } else {
                    "В избранное"
                }
            )
        }

        Text(
            text = breed.description?.takeIf { it.isNotBlank() }
                ?: "Описание отсутствует",
            style = MaterialTheme.typography.bodyLarge
        )

        Text("Темперамент: ${breed.temperament.ifBlank { "Нет данных" }}")
        Text("Продолжительность жизни: ${breed.lifeSpan.ifBlank { "Нет данных" }}")
        Text("Происхождение: ${breed.origin.orEmpty().ifBlank { "Нет данных" }}")
    }
}