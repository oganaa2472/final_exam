package com.example.survey.feature.productdetail

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.survey.navigation.ProductDetail
import com.example.survey.navigation.ProductRepositoryImpl

@Composable
fun ProductDetailScreen(modifier: Modifier = Modifier, productId:String) {

    val viewModel:ProductDetailViewModel = viewModel(){
        ProductDetailViewModel(productId, ProductRepositoryImpl())
    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
//        Text(text = "Product Detail Screen")
//        Text(text = "id: $productId")
        ListItem(
            headlineContent = {
                Text(text = uiState.product?.name ?: "")
            },
            supportingContent = {
                Text(text = uiState.product?.description ?: "")
            }   ,
            trailingContent = {
                Text(text = uiState.product?.price ?: "")
            }

        )

    }
}