package com.example.dogbreedsgallery.data

import retrofit2.http.GET
import retrofit2.http.Query

interface DogApi {
    // Загружаем список пород.
    @GET("breeds")
    suspend fun breeds(): List<BreedDto>

    // Запрашиваем до 20 фотографий выбранной породы.
    @GET("images/search")
    suspend fun photos(
        @Query("breed_ids") id: Int,
        @Query("limit") limit: Int = 20
    ): List<ImageDto>
}