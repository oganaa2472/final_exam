package com.example.survey.data

import retrofit2.http.GET

data class JokeResponse(
    val id: Int,
    val type: String,
    val setup: String,
    val punchline: String
)
