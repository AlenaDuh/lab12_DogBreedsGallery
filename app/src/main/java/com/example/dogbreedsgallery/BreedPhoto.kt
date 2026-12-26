package com.example.dogbreedsgallery

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun BreedPhoto(
    url: String,
    name: String,
    modifier: Modifier = Modifier
) {
    var loading by remember(url) { mutableStateOf(url.isNotBlank()) }

    // Заглушка для отсутствующей или недоступной фотографии.
    val placeholder = painterResource(android.R.drawable.ic_menu_gallery)

    Box(modifier, contentAlignment = Alignment.Center) {
        AsyncImage(
            model = url.takeIf { it.isNotBlank() },
            contentDescription = name,
            placeholder = placeholder,
            error = placeholder,
            fallback = placeholder,
            onLoading = { loading = true },
            onSuccess = { loading = false },
            onError = { loading = false },
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        if (loading) {
            CircularProgressIndicator(modifier = Modifier.size(28.dp))
        }
    }
}