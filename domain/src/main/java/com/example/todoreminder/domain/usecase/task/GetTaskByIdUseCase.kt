package com.example.todoreminder.domain.usecase.task

import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTaskByIdUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(taskId: Long): Flow<Task?> =
        taskRepository.getTaskById(taskId)
}
