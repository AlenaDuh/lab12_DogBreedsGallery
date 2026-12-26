package com.example.dogbreedsgallery.data

import androidx.room.withTransaction

class LocalDataSource(private val database: BreedDatabase) {
    private val dao = database.breedDao()

    val breeds = dao.observeBreeds()

    fun photos(id: Int) = dao.observePhotos(id)

    suspend fun toggleFavorite(id: Int) = dao.toggleFavorite(id)

    suspend fun saveBreeds(breeds: List<BreedEntity>) {
        database.withTransaction {
            // До обновления запоминаем, какие породы выбрал пользователь.
            val favorites = dao.favoriteIds().toSet()

            dao.saveBreeds(
                breeds.map { breed ->
                    breed.copy(isFavorite = breed.id in favorites)
                }
            )
        }
    }

    suspend fun savePhotos(id: Int, urls: List<String>) {
        // При пустом ответе сохраняем прежнюю галерею.
        if (urls.isEmpty()) return

        database.withTransaction {
            dao.clearPhotos(id)
            dao.savePhotos(urls.map { PhotoEntity(id, it) })
        }
    }
}