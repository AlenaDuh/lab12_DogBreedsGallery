package com.example.dogbreedsgallery.data

import androidx.room.Database
import androidx.room.RoomDatabase

// Указываем обе таблицы и первую версию схемы базы.
@Database(
    entities = [BreedEntity::class, PhotoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BreedDatabase : RoomDatabase() {
    abstract fun breedDao(): BreedDao
}