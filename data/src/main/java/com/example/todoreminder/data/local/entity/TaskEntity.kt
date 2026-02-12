package com.example.todoreminder.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.todoreminder.domain.model.Priority
import java.time.LocalDateTime

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val dueDate: LocalDateTime? = null,
    val reminderDateTime: LocalDateTime? = null,
    val isReminderSet: Boolean = false
)
