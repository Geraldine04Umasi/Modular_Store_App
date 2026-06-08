package com.example.modularstore.viewmodel

import com.example.modularstore.model.Product
sealed class ProductUiState {
    object Loading : ProductUiState()
    data class Success(val products: List<Product>) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
    object Empty : ProductUiState()
}