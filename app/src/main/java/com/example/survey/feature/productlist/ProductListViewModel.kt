package com.example.survey.feature.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.survey.core.worker.JokeWorker
import com.example.survey.data.Category
import com.example.survey.navigation.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class ProductListViewModel(
    private val category: Category,
    private val productRepository: ProductRepository): ViewModel() {
    private val _uiState = MutableStateFlow(ProductListUiState())
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()
    init {
        loadCategoriesCategory()
    }

    fun loadCategoriesCategory() {

        viewModelScope.launch {
            // update isLoading status to true
            _uiState.update { it.copy(isLoading = true) }

        }
        runCatching {
            // fetch categories from repository
            productRepository.getProductsByCategory(category)
            // update categories in uiState
        }.onSuccess {
                products ->
            _uiState.update { it.copy(products = products, isLoading = false) }
        }.onFailure {
                error ->
            _uiState.update { it.copy(errorMessage = error.message, isLoading = false) }
        }

    }
}