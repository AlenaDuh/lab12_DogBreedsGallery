package com.example.dogbreedsgallery.data

import com.example.dogbreedsgallery.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

fun createDogApi(): DogApi {
    val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()

            // Передаём ключ серверу в заголовке каждого запроса.
            if (BuildConfig.DOG_API_KEY.isNotBlank()) {
                request.header("x-api-key", BuildConfig.DOG_API_KEY)
            }

            chain.proceed(request.build())
        }
        .build()

    // Moshi преобразует JSON в объекты Kotlin.
    val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    return Retrofit.Builder()
        .baseUrl("https://api.thedogapi.com/v1/")
        .client(client)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(DogApi::class.java)
}