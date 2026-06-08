package com.example.modularstore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.modularstore.data.ProductRepository
import com.example.modularstore.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _favorites = MutableStateFlow<List<Product>>(emptyList())
    val favorites: StateFlow<List<Product>> = _favorites.asStateFlow()

    private val _cart = MutableStateFlow<List<Product>>(emptyList())
    val cart: StateFlow<List<Product>> = _cart.asStateFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        val list = repository.getAll()
        _uiState.value = if (list.isEmpty()) ProductUiState.Empty
        else ProductUiState.Success(list)
    }

    fun search(query: String) {
        _searchQuery.value = query
        val result = repository.search(query)
        _uiState.value = if (result.isEmpty()) ProductUiState.Empty
        else ProductUiState.Success(result)
    }

    fun filterByCategory(category: String) {
        _searchQuery.value = category
        val result = repository.getByCategory(category)
        _uiState.value = if (result.isEmpty()) ProductUiState.Empty
        else ProductUiState.Success(result)
    }

    fun clearSearch() {
        _searchQuery.value = ""
        loadProducts()
    }

    fun addProduct(name: String, description: String, price: Double, category: String, imageUrl: String) {
        if (name.isBlank() || category.isBlank()) {
            _uiState.value = ProductUiState.Error("Nombre y categoría son obligatorios")
            return
        }
        if (price <= 0) {
            _uiState.value = ProductUiState.Error("El precio debe ser mayor a 0")
            return
        }
        repository.add(
            Product(
                id = 0,
                name = name.trim(),
                description = description.trim(),
                price = price,
                category = category.trim(),
                imageUrl = imageUrl.trim()
            )
        )
        loadProducts()
    }

    fun updateProduct(product: Product) {
        if (product.name.isBlank() || product.category.isBlank()) {
            _uiState.value = ProductUiState.Error("Nombre y categoría son obligatorios")
            return
        }
        if (product.price <= 0) {
            _uiState.value = ProductUiState.Error("El precio debe ser mayor a 0")
            return
        }
        repository.update(product)
        loadProducts()
    }

    fun deleteProduct(id: Int) {
        repository.delete(id)
        // También limpiar de favoritos y carrito si estaba
        _favorites.value = _favorites.value.filter { it.id != id }
        _cart.value = _cart.value.filter { it.id != id }
        loadProducts()
    }

    fun getProductById(id: Int): Product? = repository.getById(id)

    // --- Favoritos ---
    fun toggleFavorite(product: Product) {
        _favorites.value = if (_favorites.value.any { it.id == product.id })
            _favorites.value.filter { it.id != product.id }
        else
            _favorites.value + product
    }

    fun isFavorite(productId: Int): Boolean =
        _favorites.value.any { it.id == productId }

    // --- Carrito ---
    fun addToCart(product: Product) {
        _cart.value = _cart.value + product
    }

    fun removeFromCart(product: Product) {
        _cart.value = _cart.value - product
    }

    fun clearError() {
        loadProducts()
    }
}

class ProductViewModelFactory(
    private val repository: ProductRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}