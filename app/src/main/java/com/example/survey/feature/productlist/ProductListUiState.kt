package com.example.survey.feature.productlist

import com.example.survey.data.Category
import com.example.survey.data.Product

data class ProductListUiState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)