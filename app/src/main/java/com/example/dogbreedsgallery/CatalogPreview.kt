package com.example.dogbreedsgallery

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.dogbreedsgallery.data.BreedEntity
import com.example.dogbreedsgallery.ui.theme.DogBreedsGalleryTheme

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
private fun CatalogPreview() {
    // Пример для предпросмотра в Android Studio.
    val sample = BreedEntity(
        id = 1,
        name = "Affenpinscher",
        temperament = "Curious, playful",
        origin = "Germany",
        lifeSpan = "12–15 years",
        description = "Небольшая энергичная собака",
        imageUrl = "",
        isFavorite = true
    )

    DogBreedsGalleryTheme {
        Surface {
            CatalogScreen(
                state = CatalogState(listOf(sample), loading = false),
                breeds = listOf(sample),
                search = "",
                onSearch = {},
                onRefresh = {},
                onOpen = {},
                onFavorites = {}
            )
        }
    }
}