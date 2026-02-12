package com.example.todoreminder.domain.repository

import com.example.todoreminder.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getAllTasksWithCategories(): Flow<List<Task>>
    fun getTaskById(taskId: Long): Flow<Task?>
    suspend fun insertTask(task: Task, categoryIds: List<Long>): Long
    suspend fun updateTask(task: Task, categoryIds: List<Long>)
    suspend fun deleteTask(taskId: Long)
    suspend fun setTaskCompleted(taskId: Long, isCompleted: Boolean)
    suspend fun getTasksWithActiveReminders(): List<Task>
}
