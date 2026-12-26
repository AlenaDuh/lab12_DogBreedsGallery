package com.example.dogbreedsgallery

import com.example.dogbreedsgallery.data.BreedEntity

// Состояние, по которому экран выбирает, что показать.
data class CatalogState(
    val breeds: List<BreedEntity> = emptyList(),
    val loading: Boolean = true,
    val error: String? = null
)