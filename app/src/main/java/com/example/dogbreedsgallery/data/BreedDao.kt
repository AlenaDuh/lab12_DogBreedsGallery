package com.example.dogbreedsgallery.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface BreedDao {
    // Room отправляет новый список при каждом изменении таблицы.
    @Query("SELECT * FROM breeds ORDER BY name COLLATE NOCASE")
    fun observeBreeds(): Flow<List<BreedEntity>>

    @Query("SELECT * FROM photos WHERE breedId = :id")
    fun observePhotos(id: Int): Flow<List<PhotoEntity>>

    @Query("SELECT id FROM breeds WHERE isFavorite = 1")
    suspend fun favoriteIds(): List<Int>

    // Добавляем новые породы и обновляем уже существующие.
    @Upsert
    suspend fun saveBreeds(breeds: List<BreedEntity>)

    @Query("UPDATE breeds SET isFavorite = NOT isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: Int)

    @Query("DELETE FROM photos WHERE breedId = :id")
    suspend fun clearPhotos(id: Int)

    @Upsert
    suspend fun savePhotos(photos: List<PhotoEntity>)
}