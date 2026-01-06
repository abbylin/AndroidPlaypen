package com.example.hybridandroidexpo.product

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ProductViewModel: ViewModel()  {
    private val _products = MutableLiveData<List<Product>>()
    val products: MutableLiveData<List<Product>> = _products

    init {
        loadProducts()
    }

    private fun loadProducts() {
        _products.value = (1..100).map { index ->
            Product(
                id = index,
                name = "商品 $index",
                price = (10..999).random() + (0..99).random() /100.0
            )
        }
    }
}

data class Product(
    val id: Int,
    val name: String,
    val price: Double
)