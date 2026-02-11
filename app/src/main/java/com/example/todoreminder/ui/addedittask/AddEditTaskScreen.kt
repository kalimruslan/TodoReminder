package com.example.todoreminder.ui.addedittask

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.todoreminder.model.Priority
import com.example.todoreminder.ui.components.DatePickerDialogWrapper
import com.example.todoreminder.ui.components.SelectableCategoryChip
import com.example.todoreminder.ui.components.TimePickerDialogWrapper
import com.example.todoreminder.ui.components.combineDateAndTime
import com.example.todoreminder.util.DateTimeUtils
import java.time.LocalDate
import java.time.LocalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddEditTaskScreen(
    onNavigateBack: () -> Unit,
    viewModel: AddEditTaskViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showDueDatePicker by remember { mutableStateOf(false) }
    var showDueTimePicker by remember { mutableStateOf(false) }
    var selectedDueDate by remember { mutableStateOf<LocalDate?>(null) }

    var showReminderDatePicker by remember { mutableStateOf(false) }
    var showReminderTimePicker by remember { mutableStateOf(false) }
    var selectedReminderDate by remember { mutableStateOf<LocalDate?>(null) }

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (uiState.isEditing) "Редактировать задачу" else "Новая задача")
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    TextButton(
                        onClick = { viewModel.saveTask() },
                        enabled = !uiState.isSaving
                    ) {
                        Text("Сохранить")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Title
            OutlinedTextField(
                value = uiState.title,
                onValueChange = viewModel::onTitleChange,
                label = { Text("Название") },
                isError = uiState.errorMessage != null,
                supportingText = uiState.errorMessage?.let { { Text(it) } },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Description
            OutlinedTextField(
                value = uiState.description,
                onValueChange = viewModel::onDescriptionChange,
                label = { Text("Описание") },
                minLines = 3,
                maxLines = 5,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Priority
            Text("Приоритет", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                Priority.entries.forEachIndexed { index, priority ->
                    SegmentedButton(
                        selected = uiState.priority == priority,
                        onClick = { viewModel.onPriorityChange(priority) },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = index,
                            count = Priority.entries.size
                        )
                    ) {
                        Text(priority.label)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Due date
            Text("Срок выполнения", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDueDatePicker = true }
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.CalendarToday, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = uiState.dueDate?.let { DateTimeUtils.formatDateTime(it) }
                        ?: "Не установлен",
                    style = MaterialTheme.typography.bodyLarge
                )
                if (uiState.dueDate != null) {
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = { viewModel.onDueDateChange(null) }) {
                        Icon(Icons.Default.Close, contentDescription = "Убрать срок")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Reminder
            Text("Напоминание", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Notifications, contentDescription = null)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Включить напоминание")
                }
                Switch(
                    checked = uiState.isReminderSet,
                    onCheckedChange = { viewModel.onReminderToggle(it) }
                )
            }
            if (uiState.isReminderSet) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showReminderDatePicker = true }
                        .padding(vertical = 8.dp, horizontal = 36.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = uiState.reminderDateTime?.let { DateTimeUtils.formatDateTime(it) }
                            ?: "Выберите дату и время",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Categories
            if (uiState.allCategories.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Категории", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    uiState.allCategories.forEach { category ->
                        SelectableCategoryChip(
                            category = category,
                            selected = category.id in uiState.selectedCategoryIds,
                            onToggle = { viewModel.onCategoryToggle(category.id) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    // Due date picker flow
    if (showDueDatePicker) {
        DatePickerDialogWrapper(
            initialDate = uiState.dueDate?.toLocalDate(),
            onDateSelected = { date ->
                selectedDueDate = date
                showDueDatePicker = false
                showDueTimePicker = true
            },
            onDismiss = { showDueDatePicker = false }
        )
    }
    if (showDueTimePicker) {
        TimePickerDialogWrapper(
            initialTime = uiState.dueDate?.toLocalTime(),
            onTimeSelected = { time ->
                selectedDueDate?.let { date ->
                    viewModel.onDueDateChange(combineDateAndTime(date, time))
                }
                showDueTimePicker = false
            },
            onDismiss = { showDueTimePicker = false }
        )
    }

    // Reminder date picker flow
    if (showReminderDatePicker) {
        DatePickerDialogWrapper(
            initialDate = uiState.reminderDateTime?.toLocalDate(),
            onDateSelected = { date ->
                selectedReminderDate = date
                showReminderDatePicker = false
                showReminderTimePicker = true
            },
            onDismiss = { showReminderDatePicker = false }
        )
    }
    if (showReminderTimePicker) {
        TimePickerDialogWrapper(
            initialTime = uiState.reminderDateTime?.toLocalTime(),
            onTimeSelected = { time ->
                selectedReminderDate?.let { date ->
                    viewModel.onReminderDateTimeChange(combineDateAndTime(date, time))
                }
                showReminderTimePicker = false
            },
            onDismiss = { showReminderTimePicker = false }
        )
    }
}
