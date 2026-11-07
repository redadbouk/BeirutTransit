package com.example.beiruttransit.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

const val BASE_URL = "https://6aef4a8cb9925b27ce16cba4.mockapi.io/"

interface TransitApi {
    @GET("lines")
    suspend fun getLines(): List<Line>
}

object RetrofitClient {
    private val json = Json { ignoreUnknownKeys = true }

    val api: TransitApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(TransitApi::class.java)
}
