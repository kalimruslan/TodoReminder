package com.example.todoreminder.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.todoreminder.feature.addedittask.AddEditTaskScreen
import com.example.todoreminder.feature.categories.CategoriesScreen
import com.example.todoreminder.feature.tasks.TaskListScreen

@Composable
fun TodoNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = TaskListRoute
    ) {
        composable<TaskListRoute> {
            TaskListScreen(
                onNavigateToAddTask = {
                    navController.navigate(AddEditTaskRoute())
                },
                onNavigateToEditTask = { taskId ->
                    navController.navigate(AddEditTaskRoute(taskId = taskId))
                },
                onNavigateToCategories = {
                    navController.navigate(CategoriesRoute)
                }
            )
        }
        composable<AddEditTaskRoute> {
            AddEditTaskScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable<CategoriesRoute> {
            CategoriesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
