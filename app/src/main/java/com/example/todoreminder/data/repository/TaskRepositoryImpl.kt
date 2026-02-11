package com.example.todoreminder.data.repository

import com.example.todoreminder.data.local.dao.TaskDao
import com.example.todoreminder.data.local.entity.TaskCategoryCrossRef
import com.example.todoreminder.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasksWithCategories(): Flow<List<Task>> =
        taskDao.getAllTasksWithCategories().map { list ->
            list.map { it.toDomain() }
        }

    override fun getTaskById(taskId: Long): Flow<Task?> =
        taskDao.getTaskWithCategoriesById(taskId).map { it?.toDomain() }

    override suspend fun insertTask(task: Task, categoryIds: List<Long>): Long {
        val taskId = taskDao.insertTask(task.toEntity())
        categoryIds.forEach { catId ->
            taskDao.insertTaskCategoryCrossRef(
                TaskCategoryCrossRef(taskId = taskId, categoryId = catId)
            )
        }
        return taskId
    }

    override suspend fun updateTask(task: Task, categoryIds: List<Long>) {
        taskDao.updateTask(task.toEntity())
        taskDao.deleteTaskCategoryCrossRefs(task.id)
        categoryIds.forEach { catId ->
            taskDao.insertTaskCategoryCrossRef(
                TaskCategoryCrossRef(taskId = task.id, categoryId = catId)
            )
        }
    }

    override suspend fun deleteTask(taskId: Long) {
        taskDao.deleteTaskById(taskId)
    }

    override suspend fun setTaskCompleted(taskId: Long, isCompleted: Boolean) {
        taskDao.setTaskCompleted(taskId, isCompleted)
    }

    override suspend fun getTasksWithActiveReminders(): List<Task> =
        taskDao.getTasksWithActiveReminders().map { it.toDomain() }
}
