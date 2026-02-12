package com.example.todoreminder.feature.tasks

import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.model.FilterState
import com.example.todoreminder.domain.model.Task

data class TaskListUiState(
    val tasks: List<Task> = emptyList(),
    val allCategories: List<Category> = emptyList(),
    val filterState: FilterState = FilterState(),
    val isLoading: Boolean = true
)
