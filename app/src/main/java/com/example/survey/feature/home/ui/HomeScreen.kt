package com.example.survey.feature.home.ui


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.survey.data.Category
import com.example.survey.navigation.ProductRepositoryImpl

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onCategoryClick: (Category) -> Unit,
    onSettingClick: () -> Unit
) {
    val viewModel: HomeViewModel = viewModel(){
        HomeViewModel(ProductRepositoryImpl())
    }



    val uiState by  viewModel.uiState.collectAsStateWithLifecycle()


    LazyColumn(modifier = modifier){
        items(uiState.categories){ category ->
            ListItem(
                headlineContent = {
                    Text(text = category.name)
                },
                trailingContent = {
                    Image(imageVector = Icons.Default.PlayArrow, contentDescription = "Arrow")
                },

                modifier =Modifier.clickable {
                    // add product list key to the backstack
//                    backStack.add(ProductList(category))
                    onCategoryClick(category)
                }
            )
            HorizontalDivider()
        }
        item{
            ListItem(
                headlineContent = {
                    Text(text = "Setting")
                },
                trailingContent = {
                    Image(imageVector = Icons.Default.PlayArrow, contentDescription = "Arrow")
                },
                modifier = Modifier.clickable {
                    onSettingClick()
                }

            )
        }


    }
}