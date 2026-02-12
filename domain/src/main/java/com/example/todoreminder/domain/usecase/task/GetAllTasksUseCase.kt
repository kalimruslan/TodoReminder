package com.example.todoreminder.domain.usecase.task

import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(): Flow<List<Task>> =
        taskRepository.getAllTasksWithCategories()
}
