package com.example.survey.feature.productdetail
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.survey.navigation.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val productId: String,
    private val productRepository: ProductRepository): ViewModel() {
    private val _uiState = MutableStateFlow(ProductDetailUiState())
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()

    init {
        loadProductDetail()
    }
    fun loadProductDetail() {
        viewModelScope.launch {
            // update isLoading status to true
            _uiState.update { it.copy(isLoading = true) }
        }

        runCatching { productRepository.getProductById(productId) }
            .onSuccess { product ->
                _uiState.update { it.copy(product = product, isLoading = false) }
            }
            .onFailure { error ->
                _uiState.update { it.copy(errorMessage = error.message, isLoading = false) }
            }
    }
}