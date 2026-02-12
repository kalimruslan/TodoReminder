package com.example.todoreminder.domain.usecase.task

import com.example.todoreminder.domain.repository.TaskRepository
import javax.inject.Inject

class SetTaskCompletedUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long, isCompleted: Boolean) =
        taskRepository.setTaskCompleted(taskId, isCompleted)
}
