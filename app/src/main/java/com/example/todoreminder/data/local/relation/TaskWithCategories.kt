package com.example.todoreminder.data.local.relation

import com.example.todoreminder.data.local.entity.CategoryEntity
import com.example.todoreminder.data.local.entity.TaskEntity

data class TaskWithCategories(
    val task: TaskEntity,
    val categories: List<CategoryEntity>
)
