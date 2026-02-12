package com.example.todoreminder.domain.model

data class FilterState(
    val showCompleted: Boolean = true,
    val showUncompleted: Boolean = true,
    val selectedPriorities: Set<Priority> = Priority.entries.toSet(),
    val selectedCategoryIds: Set<Long> = emptySet(),
    val sortOrder: SortOrder = SortOrder.DATE_CREATED_DESC
)
