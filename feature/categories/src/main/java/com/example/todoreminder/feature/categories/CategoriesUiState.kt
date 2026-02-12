package com.example.todoreminder.feature.categories

import com.example.todoreminder.domain.model.Category

data class CategoriesUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = true
)
