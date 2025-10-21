package com.example.survey.feature.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.survey.navigation.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel( private val productRepository: ProductRepository): ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    init {
        loadCategories()
    }
    fun loadCategories() {
        viewModelScope.launch {

            // update isLoading status to true
            _uiState.update { it.copy(isLoading = true) }
        }

        runCatching {
            // fetch categories from repository
            productRepository.getProductCategories()
            // update categories in uiState


        }.onSuccess {
                categories ->
            _uiState.update { it.copy(categories = categories, isLoading = false) }

        }.onFailure {
                error ->
            _uiState.update { it.copy(errorMessage = error.message, isLoading = false) }

        }
        // fetch categories from repository

    }
}