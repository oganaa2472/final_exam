package com.example.survey.feature.productlist


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.survey.core.worker.JokeWorker
import com.example.survey.data.Category
//import com.example.survey.nav.ProductRepositoryImpl
import com.example.survey.navigation.ProductRepository
import com.example.survey.navigation.ProductRepositoryImpl
import kotlinx.coroutines.delay
import java.util.concurrent.TimeUnit

@Composable
fun ProductListScreen(
    category: Category,
    modifier: Modifier = Modifier,
    onProductClick: (String) -> Unit
) {
    val context = LocalContext.current

    var joke by remember { mutableStateOf("Loading...") }
    val scope = rememberCoroutineScope()
// 30*60000
    LaunchedEffect(Unit) {
        // Run the worker every 30 seconds manually
        while (true) {
            val workRequest = OneTimeWorkRequestBuilder<JokeWorker>().build()
            WorkManager.getInstance(context).enqueue(workRequest)
            delay(3000) // Wait a bit for result
            joke = JokeWorker.latestJoke
            delay(30*60000) // Wait 30 minutes before next fetch
        }
    }

    val viewModel: ProductListViewModel = viewModel(){
        ProductListViewModel(category, ProductRepositoryImpl())

    }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        Text("Today's Joke:")
        Spacer(modifier = Modifier.height(24.dp))
        Text(joke, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(24.dp))
        Text(text ="Category Name ${category.name}" )
        LazyColumn {
            items(uiState.products) { product ->
                ListItem(
                    headlineContent = {
                        Text(text = product.name)

                    } ,
                    modifier = Modifier.clickable {
                        // backstack add product detail
                        onProductClick(product.id)
                    }
                )
            }
        }
    }


}