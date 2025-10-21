package com.example.survey.feature.productdetail
import com.example.survey.data.Product

data class ProductDetailUiState(
    val product: Product? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)