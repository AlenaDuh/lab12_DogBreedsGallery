package com.example.dogbreedsgallery.data

class RemoteDataSource(private val api: DogApi) {
    suspend fun breeds(): List<BreedEntity> {
        return api.breeds().map { breed ->
            BreedEntity(
                id = breed.id,
                name = breed.name,
                temperament = breed.temperament.orEmpty(),
                origin = breed.origin,
                lifeSpan = breed.lifeSpan.orEmpty(),

                // Если описания нет, используем историю или назначение породы.
                description = breed.description
                    ?: breed.history
                    ?: breed.bredFor,

                // У некоторых пород сервер передаёт только номер изображения.
                imageUrl = breed.image?.url
                    ?: breed.imageId?.let {
                        "https://cdn2.thedogapi.com/images/$it.jpg"
                    }.orEmpty()
            )
        }
    }

    suspend fun photos(id: Int): List<String> {
        return api.photos(id)
            .mapNotNull { it.url }
            .filter { it.isNotBlank() }
            .distinct()
    }
}