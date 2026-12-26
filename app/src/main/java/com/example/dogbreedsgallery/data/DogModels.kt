package com.example.dogbreedsgallery.data

import com.squareup.moshi.Json

data class ImageDto(
    val url: String? = null
)

// DTO описывает поля ответа The Dog API.
data class BreedDto(
    val id: Int,
    val name: String,
    val temperament: String? = null,
    val origin: String? = null,
    @param:Json(name = "life_span") val lifeSpan: String? = null,
    val description: String? = null,
    val history: String? = null,
    @param:Json(name = "bred_for") val bredFor: String? = null,
    @param:Json(name = "reference_image_id") val imageId: String? = null,
    val image: ImageDto? = null
)