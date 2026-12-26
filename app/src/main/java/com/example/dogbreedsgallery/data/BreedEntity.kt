package com.example.dogbreedsgallery.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Одна строка таблицы breeds — одна порода.
@Entity(tableName = "breeds")
data class BreedEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val temperament: String,
    val origin: String?,
    val lifeSpan: String,
    val description: String?,
    val imageUrl: String,
    val isFavorite: Boolean = false
)

// Для одной породы можно сохранить несколько адресов фотографий.
@Entity(tableName = "photos", primaryKeys = ["breedId", "url"])
data class PhotoEntity(
    val breedId: Int,
    val url: String
)