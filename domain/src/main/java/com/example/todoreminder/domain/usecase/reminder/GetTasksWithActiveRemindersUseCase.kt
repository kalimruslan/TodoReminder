package com.example.todoreminder.domain.usecase.reminder

import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.repository.TaskRepository
import javax.inject.Inject

class GetTasksWithActiveRemindersUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(): List<Task> =
        taskRepository.getTasksWithActiveReminders()
}
