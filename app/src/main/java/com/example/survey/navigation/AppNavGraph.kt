package com.example.mynavigationapp.nav





import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.survey.data.Category
import com.example.survey.feature.home.ui.HomeScreen
import com.example.survey.feature.productdetail.ProductDetailScreen
import com.example.survey.feature.productlist.ProductListScreen
import com.example.survey.feature.setting.SettingScreen
import com.example.survey.navigation.AppNavKey
import androidx.navigation3.runtime.NavKey
import com.example.survey.feature.productdetail.ui.screen.ItemListScreen
import kotlinx.serialization.Serializable
interface AppNavKey: NavKey
@Serializable
object Home: AppNavKey
@Serializable
data class ProductList(val category: Category): AppNavKey
@Serializable
data class ProductDetail(val productId: String): AppNavKey
@Serializable
object Settings: AppNavKey
@Composable
fun AppNavGraph(modifier: Modifier = Modifier) {

    val backStack = rememberNavBackStack<AppNavKey>(ProductList(Category.ProductList))

    // Navigation functions
    fun navigateToSetting() {
        backStack.add(Settings)
    }

    fun navigateToProductList(category: Category) {
        backStack.add(ProductList(category))
    }

    fun navigateToProductDetail(productId: String) {
        backStack.add(ProductDetail(productId))
    }

    // Observe current screen
//    val currentEntry by backStack.currentEntryAsState()
//    val currentDestination = currentEntry?.key

    Scaffold(
        bottomBar = {
            // Show bottom bar only on specific screens
            NavigationBar {

                NavigationBarItem(

                    icon = {

                        BadgedBox(
                            badge = {

                                if(backStack.lastOrNull() == ProductList(Category.ProductList))
                                    Badge {
                                        val count = 10
                                        Text(text = count.toString())
                                    }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home"
                            )

                        }

                    },
                    label = { Text(text = "Home") },
                    selected = backStack.lastOrNull() == ProductList(Category.ProductList),
                    onClick = { /*TODO*/
                        backStack.clear()
                        backStack.add(ProductList(Category.ProductList))
                    },


                    )
                NavigationBarItem(

                    label = { Text(text = "Settings") },
                    selected =  backStack.lastOrNull() == Settings,
                    onClick = {
                        backStack.clear()
                        backStack.add(Settings)
                    },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings"
                        )
                    },

                    )

            }

        }
    ) { innerPadding ->
        val innerModifier = modifier.padding(innerPadding)

        NavDisplay(
            backStack = backStack,
            modifier = innerModifier,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSavedStateNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Home> {
                    HomeScreen(
                        onCategoryClick = ::navigateToProductList,
                        onSettingClick = ::navigateToSetting,
                        modifier = innerModifier
                    )
                }

                entry<ProductList> { productList ->
                    val category = productList.category
                    ProductListScreen(
                        category = category,
                        modifier = innerModifier,
                        onProductClick = ::navigateToProductDetail
                    )
                }

                entry<ProductDetail> { productDetail ->
                    val id = productDetail.productId
                    ItemListScreen(
                        modifier = innerModifier,
//                        productId = id
                    )
                }

                entry<Settings> {
                    SettingScreen(modifier = innerModifier)
                }
            }

        )
    }
}