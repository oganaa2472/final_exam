package com.example.survey.feature.productdetail.ui.state

import com.example.survey.core.database.entity.Item


data class ItemListUiState(
    val items: List<Item> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)