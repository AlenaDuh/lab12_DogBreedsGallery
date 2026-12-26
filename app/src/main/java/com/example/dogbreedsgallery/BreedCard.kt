package com.example.dogbreedsgallery

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.dogbreedsgallery.data.BreedEntity

@Composable
fun BreedCard(breed: BreedEntity, onOpen: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen(breed.id) }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BreedPhoto(
                url = breed.imageUrl,
                name = breed.name,
                modifier = Modifier.size(92.dp)
            )

            Column(Modifier.weight(1f)) {
                // Звезда показывает, что порода уже в избранном.
                Text(
                    text = if (breed.isFavorite) "★ ${breed.name}" else breed.name,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = breed.description?.takeIf { it.isNotBlank() }
                        ?: breed.temperament.ifBlank { "Описание отсутствует" },
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}