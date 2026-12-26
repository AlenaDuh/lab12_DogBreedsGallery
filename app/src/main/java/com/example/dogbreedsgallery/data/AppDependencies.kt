package com.example.dogbreedsgallery.data

import android.content.Context
import androidx.room.Room

object AppDependencies {
    private var instance: BreedRepository? = null

    // Создаём репозиторий один раз и повторно используем его.
    fun repository(context: Context): BreedRepository = synchronized(this) {
        instance ?: run {
            val database = Room.databaseBuilder(
                context.applicationContext,
                BreedDatabase::class.java,
                "dog_breeds.db"
            ).build()

            BreedRepository(
                local = LocalDataSource(database),
                remote = RemoteDataSource(createDogApi())
            ).also { instance = it }
        }
    }
}