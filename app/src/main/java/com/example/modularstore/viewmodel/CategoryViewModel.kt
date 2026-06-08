package com.example.modularstore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.modularstore.data.CategoryRepository
import com.example.modularstore.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
class CategoryViewModel(
    private val repository: CategoryRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<CategoryUiState>(CategoryUiState.Loading)
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    fun loadCategories() {
        val list = repository.getAll()
        _uiState.value = if (list.isEmpty()) CategoryUiState.Empty
        else CategoryUiState.Success(list)
    }

    fun addCategory(name: String, description: String) {
        if (name.isBlank()) {
            _uiState.value = CategoryUiState.Error("El nombre no puede estar vacío")
            return
        }
        repository.add(Category(id = 0, name = name.trim(), description = description.trim()))
        loadCategories()
    }

    fun updateCategory(category: Category) {
        if (category.name.isBlank()) {
            _uiState.value = CategoryUiState.Error("El nombre no puede estar vacío")
            return
        }
        repository.update(category)
        loadCategories()
    }

    fun deleteCategory(id: Int) {
        repository.delete(id)
        loadCategories()
    }

    fun clearError() {
        loadCategories()
    }
}

class CategoryViewModelFactory(
    private val repository: CategoryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CategoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CategoryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
