package com.example.dogbreedsgallery.data

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class BreedRepository(
    private val local: LocalDataSource,
    private val remote: RemoteDataSource
) {
    // Экран всегда получает каталог из Room.
    val breeds = local.breeds

    private val refreshLock = Mutex()

    fun photos(id: Int) = local.photos(id).map { photos ->
        photos.map { it.url }
    }

    suspend fun refresh() = refreshLock.withLock {
        // Записываем каталог только после успешной загрузки.
        val downloaded = remote.breeds()
        if (downloaded.isNotEmpty()) {
            local.saveBreeds(downloaded)
        }
    }

    suspend fun refreshPhotos(id: Int) {
        local.savePhotos(id, remote.photos(id))
    }

    suspend fun toggleFavorite(id: Int) {
        local.toggleFavorite(id)
    }
}