package com.example.survey.navigation


import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import com.example.survey.data.Category
interface AppNavKey: NavKey
@Serializable
object Home: AppNavKey
@Serializable
data class ProductList(val category: Category): AppNavKey
@Serializable
data class ProductDetail(val productId: String): AppNavKey
@Serializable
object Settings: AppNavKey