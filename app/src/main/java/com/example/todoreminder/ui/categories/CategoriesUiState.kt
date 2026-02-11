package com.example.todoreminder.ui.categories

import com.example.todoreminder.model.Category

data class CategoriesUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = true
)
