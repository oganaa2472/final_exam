package com.example.survey.navigation

import com.example.survey.data.Category
import com.example.survey.data.Product
class ProductRepositoryImpl: ProductRepository {

    private val products = listOf<Product>(
        Product("1", "Electronics", "Description 1", "10.0", Category.ProductList),

        Product("2", "Clothing", "Description 2", "10.0", Category.ProductList),
        Product("3", "Books", "Description 3", "10.0", Category.ProductList),
        Product("4", "Product 4", "Description 4", "10.0", Category.ProductDetail),
        Product("5", "Product 5", "Description 5", "10.0", Category.ProductDetail),
        Product("6", "Product 6", "Description 6", "10.0", Category.ProductDetail),

//        Product("7", "Product 7", "Description 7", "10.0", Category.ProductList),
//        Product("8", "Product 8", "Description 8", "10.0", Category.ProductList),
//        Product("9", "Product 9", "Description 9", "10.0", Category.ProductList),
    )
    override fun getProductCategories() = Category.entries.toList().toList()


    override fun getProductsByCategory(category: Category): List<Product> {
//        TODO("Not yet implemented")
        return products.filter { it.cat == category }
    }


    override fun getProductById(id: String): Product? {
//        TODO("Not yet implemented")
//        return products.find { it.id == id } }
        return products.find { it.id == id }  }
}