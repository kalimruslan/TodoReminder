package com.example.todoreminder.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object TaskListRoute

@Serializable
data class AddEditTaskRoute(val taskId: Long = -1L)

@Serializable
object CategoriesRoute
