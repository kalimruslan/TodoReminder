package com.example.todoreminder.feature.addedittask

import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.model.Priority
import java.time.LocalDateTime

data class AddEditTaskUiState(
    val title: String = "",
    val description: String = "",
    val priority: Priority = Priority.MEDIUM,
    val dueDate: LocalDateTime? = null,
    val reminderDateTime: LocalDateTime? = null,
    val isReminderSet: Boolean = false,
    val selectedCategoryIds: Set<Long> = emptySet(),
    val allCategories: List<Category> = emptyList(),
    val isEditing: Boolean = false,
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
    val errorMessage: String? = null
)
