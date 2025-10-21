package com.example.survey.feature.home.ui

import com.example.survey.data.Category

data class HomeUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)