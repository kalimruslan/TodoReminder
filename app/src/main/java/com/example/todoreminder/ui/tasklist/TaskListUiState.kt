package com.example.todoreminder.ui.tasklist

import com.example.todoreminder.model.Category
import com.example.todoreminder.model.FilterState
import com.example.todoreminder.model.Task

data class TaskListUiState(
    val tasks: List<Task> = emptyList(),
    val allCategories: List<Category> = emptyList(),
    val filterState: FilterState = FilterState(),
    val isLoading: Boolean = true
)
