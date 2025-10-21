package com.example.survey.feature.productlist.data.Service

import com.example.survey.data.JokeResponse
import retrofit2.http.GET


interface JokeApiService {
    @GET("random_joke")
    suspend fun getRandomJoke(): JokeResponse
}