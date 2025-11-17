package com.example.foodshop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodshop.data.DataRepository
import com.example.foodshop.data.FilterChip
import com.example.foodshop.data.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductsViewModel : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _filters = MutableStateFlow<List<FilterChip>>(emptyList())
    val filters: StateFlow<List<FilterChip>> = _filters.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun loadProducts(categoryId: Int) {
        viewModelScope.launch {
            _products.value = DataRepository.getProducts(categoryId)
            if (categoryId == 1) {
                _filters.value = DataRepository.getVegetableFilters()
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFilter(filterId: Int) {
        _filters.value = _filters.value.map {
            if (it.id == filterId) it.copy(isSelected = !it.isSelected)
            else it
        }
    }

    fun toggleFavorite(productId: Int) {
        _products.value = _products.value.map {
            if (it.id == productId) it.copy(isFavorite = !it.isFavorite)
            else it
        }
    }

    fun getFilteredProducts(): List<Product> {
        return if (_searchQuery.value.isEmpty()) {
            _products.value
        } else {
            _products.value.filter {
                it.name.contains(_searchQuery.value, ignoreCase = true)
            }
        }
    }
}
