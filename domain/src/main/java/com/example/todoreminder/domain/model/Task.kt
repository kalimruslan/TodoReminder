package com.example.todoreminder.domain.model

import java.time.LocalDateTime

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val dueDate: LocalDateTime? = null,
    val reminderDateTime: LocalDateTime? = null,
    val isReminderSet: Boolean = false,
    val categories: List<Category> = emptyList()
)
