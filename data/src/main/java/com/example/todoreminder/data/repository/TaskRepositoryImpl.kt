package com.example.todoreminder.data.repository

import com.example.todoreminder.data.local.dao.TaskDao
import com.example.todoreminder.data.local.entity.TaskCategoryCrossRef
import com.example.todoreminder.data.local.relation.TaskWithCategories
import com.example.todoreminder.data.mapper.toDomain
import com.example.todoreminder.data.mapper.toEntity
import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasksWithCategories(): Flow<List<Task>> =
        taskDao.getAllTasks().map { taskEntities ->
            taskEntities.map { entity ->
                val categories = taskDao.getCategoriesForTask(entity.id)
                TaskWithCategories(task = entity, categories = categories).toDomain()
            }
        }

    override fun getTaskById(taskId: Long): Flow<Task?> =
        taskDao.getTaskFlowById(taskId).map { entity ->
            entity?.let {
                val categories = taskDao.getCategoriesForTask(it.id)
                TaskWithCategories(task = it, categories = categories).toDomain()
            }
        }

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
