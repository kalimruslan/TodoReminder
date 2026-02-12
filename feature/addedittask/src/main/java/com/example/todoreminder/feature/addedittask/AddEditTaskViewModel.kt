package com.example.todoreminder.feature.addedittask

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoreminder.domain.model.Priority
import com.example.todoreminder.domain.model.Task
import com.example.todoreminder.domain.usecase.category.GetAllCategoriesUseCase
import com.example.todoreminder.domain.usecase.task.GetTaskByIdUseCase
import com.example.todoreminder.domain.usecase.task.InsertTaskUseCase
import com.example.todoreminder.domain.usecase.task.UpdateTaskUseCase
import com.example.todoreminder.notification.AlarmScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

@HiltViewModel
class AddEditTaskViewModel @Inject constructor(
    private val getTaskByIdUseCase: GetTaskByIdUseCase,
    private val insertTaskUseCase: InsertTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val getAllCategoriesUseCase: GetAllCategoriesUseCase,
    private val alarmScheduler: AlarmScheduler,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val taskId: Long = savedStateHandle.get<Long>("taskId") ?: -1L
    private val _uiState = MutableStateFlow(AddEditTaskUiState())
    val uiState: StateFlow<AddEditTaskUiState> = _uiState.asStateFlow()

    init {
        loadCategories()
        if (taskId != -1L) {
            loadTask(taskId)
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            getAllCategoriesUseCase().collect { cats ->
                _uiState.update { it.copy(allCategories = cats) }
            }
        }
    }

    private fun loadTask(id: Long) {
        viewModelScope.launch {
            getTaskByIdUseCase(id).first()?.let { task ->
                _uiState.update {
                    it.copy(
                        title = task.title,
                        description = task.description,
                        priority = task.priority,
                        dueDate = task.dueDate,
                        reminderDateTime = task.reminderDateTime,
                        isReminderSet = task.isReminderSet,
                        selectedCategoryIds = task.categories.map { c -> c.id }.toSet(),
                        isEditing = true
                    )
                }
            }
        }
    }

    fun onTitleChange(title: String) {
        _uiState.update { it.copy(title = title, errorMessage = null) }
    }

    fun onDescriptionChange(description: String) {
        _uiState.update { it.copy(description = description) }
    }

    fun onPriorityChange(priority: Priority) {
        _uiState.update { it.copy(priority = priority) }
    }

    fun onDueDateChange(dueDate: LocalDateTime?) {
        _uiState.update { it.copy(dueDate = dueDate) }
    }

    fun onReminderDateTimeChange(reminderDateTime: LocalDateTime?) {
        _uiState.update {
            it.copy(
                reminderDateTime = reminderDateTime,
                isReminderSet = reminderDateTime != null
            )
        }
    }

    fun onReminderToggle(enabled: Boolean) {
        _uiState.update {
            it.copy(
                isReminderSet = enabled,
                reminderDateTime = if (!enabled) null else it.reminderDateTime
            )
        }
    }

    fun onCategoryToggle(categoryId: Long) {
        _uiState.update { state ->
            val newSet = if (categoryId in state.selectedCategoryIds) {
                state.selectedCategoryIds - categoryId
            } else {
                state.selectedCategoryIds + categoryId
            }
            state.copy(selectedCategoryIds = newSet)
        }
    }

    fun saveTask() {
        val state = _uiState.value
        if (state.title.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Название не может быть пустым") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }

            val task = Task(
                id = if (state.isEditing) taskId else 0,
                title = state.title.trim(),
                description = state.description.trim(),
                priority = state.priority,
                dueDate = state.dueDate,
                reminderDateTime = state.reminderDateTime,
                isReminderSet = state.isReminderSet && state.reminderDateTime != null
            )
            val categoryIds = state.selectedCategoryIds.toList()

            val savedId = if (state.isEditing) {
                updateTaskUseCase(task, categoryIds)
                taskId
            } else {
                insertTaskUseCase(task, categoryIds)
            }

            val reminderDt = task.reminderDateTime
            if (task.isReminderSet && reminderDt != null) {
                val millis = reminderDt
                    .atZone(ZoneId.systemDefault())
                    .toInstant().toEpochMilli()
                if (millis > System.currentTimeMillis()) {
                    alarmScheduler.scheduleAlarm(savedId, millis, task.title)
                }
            } else {
                alarmScheduler.cancelAlarm(savedId)
            }

            _uiState.update { it.copy(isSaving = false, isSaved = true) }
        }
    }
}
