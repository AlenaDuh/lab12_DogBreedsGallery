package com.example.dogbreedsgallery

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dogbreedsgallery.data.BreedEntity

@Composable
fun PhotoGallery(breed: BreedEntity, model: BreedViewModel) {
    val photos by remember(breed.id) {
        model.photos(breed.id)
    }.collectAsStateWithLifecycle(initialValue = emptyList())

    // Запрашиваем галерею при открытии выбранной породы.
    LaunchedEffect(breed.id) {
        model.loadPhotos(breed.id)
    }

    // Ставим главное фото первым и убираем повторяющиеся ссылки.
    val urls = (listOf(breed.imageUrl) + photos)
        .filter { it.isNotBlank() }
        .distinct()
        .ifEmpty { listOf("") }

    val pager = rememberPagerState(pageCount = { urls.size })

    Column {
        HorizontalPager(
            state = pager,
            modifier = Modifier.fillMaxWidth().height(280.dp)
        ) { page ->
            BreedPhoto(
                url = urls[page],
                name = breed.name,
                modifier = Modifier.fillMaxSize()
            )
        }

        if (urls.first().isNotBlank()) {
            Text("Фото ${pager.currentPage + 1} из ${urls.size}")
        }
    }
}