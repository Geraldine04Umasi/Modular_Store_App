package com.example.modularstore.viewmodel

import com.example.modularstore.model.Category
sealed class CategoryUiState {
    object Loading : CategoryUiState()
    data class Success(val categories: List<Category>) : CategoryUiState()
    data class Error(val message: String) : CategoryUiState()
    object Empty : CategoryUiState()
}