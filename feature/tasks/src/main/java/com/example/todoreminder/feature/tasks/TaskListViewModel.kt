package com.example.todoreminder.feature.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoreminder.domain.model.FilterState
import com.example.todoreminder.domain.model.SortOrder
import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.usecase.category.GetAllCategoriesUseCase
import com.example.todoreminder.domain.usecase.task.DeleteTaskUseCase
import com.example.todoreminder.domain.usecase.task.GetAllTasksUseCase
import com.example.todoreminder.domain.usecase.task.SetTaskCompletedUseCase
import com.example.todoreminder.notification.AlarmScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(
    private val getAllTasksUseCase: GetAllTasksUseCase,
    private val getAllCategoriesUseCase: GetAllCategoriesUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val setTaskCompletedUseCase: SetTaskCompletedUseCase,
    private val alarmScheduler: AlarmScheduler
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskListUiState())
    val uiState: StateFlow<TaskListUiState> = _uiState.asStateFlow()

    private val _filterState = MutableStateFlow(FilterState())

    init {
        viewModelScope.launch {
            combine(
                getAllTasksUseCase(),
                getAllCategoriesUseCase(),
                _filterState
            ) { tasks, categories, filter ->
                val filtered = applyFilters(tasks, filter)
                val sorted = applySorting(filtered, filter.sortOrder)
                TaskListUiState(
                    tasks = sorted,
                    allCategories = categories,
                    filterState = filter,
                    isLoading = false
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun toggleTaskCompleted(taskId: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            setTaskCompletedUseCase(taskId, isCompleted)
            if (isCompleted) {
                alarmScheduler.cancelAlarm(taskId)
            }
        }
    }

    fun deleteTask(taskId: Long) {
        viewModelScope.launch {
            alarmScheduler.cancelAlarm(taskId)
            deleteTaskUseCase(taskId)
        }
    }

    fun updateFilter(newFilter: FilterState) {
        _filterState.value = newFilter
    }

    private fun applyFilters(tasks: List<Task>, filter: FilterState): List<Task> {
        return tasks.filter { task ->
            val completionMatch = when {
                filter.showCompleted && filter.showUncompleted -> true
                filter.showCompleted -> task.isCompleted
                filter.showUncompleted -> !task.isCompleted
                else -> false
            }
            val priorityMatch = task.priority in filter.selectedPriorities
            val categoryMatch = filter.selectedCategoryIds.isEmpty() ||
                task.categories.any { it.id in filter.selectedCategoryIds }
            completionMatch && priorityMatch && categoryMatch
        }
    }

    private fun applySorting(tasks: List<Task>, sortOrder: SortOrder): List<Task> {
        return when (sortOrder) {
            SortOrder.DATE_CREATED_DESC -> tasks.sortedByDescending { it.createdAt }
            SortOrder.DATE_CREATED_ASC -> tasks.sortedBy { it.createdAt }
            SortOrder.DUE_DATE_ASC -> tasks.sortedWith(compareBy(nullsLast()) { it.dueDate })
            SortOrder.DUE_DATE_DESC -> tasks.sortedWith(compareByDescending(nullsFirst()) { it.dueDate })
            SortOrder.PRIORITY_HIGH_FIRST -> tasks.sortedByDescending { it.priority.level }
            SortOrder.PRIORITY_LOW_FIRST -> tasks.sortedBy { it.priority.level }
            SortOrder.ALPHABETICAL -> tasks.sortedBy { it.title.lowercase() }
        }
    }
}
