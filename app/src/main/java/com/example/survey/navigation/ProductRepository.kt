package com.example.survey.navigation

import com.example.survey.data.Category
import com.example.survey.data.Product

interface ProductRepository {
    fun getProductCategories(): List<Category>
    fun getProductsByCategory(category: Category): List<Product>
    fun getProductById(id: String): Product?
}