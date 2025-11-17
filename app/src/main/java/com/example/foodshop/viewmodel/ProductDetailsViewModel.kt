package com.example.foodshop.viewmodel

import androidx.lifecycle.ViewModel
import com.example.foodshop.data.DataRepository
import com.example.foodshop.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductDetailsViewModel : ViewModel() {
    private val _product = MutableStateFlow<Product?>(null)
    val product: StateFlow<Product?> = _product.asStateFlow()

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity.asStateFlow()

    fun loadProduct(productId: Int, categoryId: Int) {
        val products = DataRepository.getProducts(categoryId)
        _product.value = products.find { it.id == productId }
    }

    fun increaseQuantity() {
        _quantity.value += 1
    }

    fun decreaseQuantity() {
        if (_quantity.value > 1) {
            _quantity.value -= 1
        }
    }

    fun toggleFavorite() {
        _product.value = _product.value?.copy(isFavorite = !_product.value!!.isFavorite)
    }
}
