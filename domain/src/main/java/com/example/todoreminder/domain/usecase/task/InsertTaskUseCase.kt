package com.example.todoreminder.domain.usecase.task

import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.repository.TaskRepository
import javax.inject.Inject

class InsertTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(task: Task, categoryIds: List<Long>): Long =
        taskRepository.insertTask(task, categoryIds)
}
