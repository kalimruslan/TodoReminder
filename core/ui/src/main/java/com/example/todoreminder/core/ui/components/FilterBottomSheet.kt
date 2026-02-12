package com.example.todoreminder.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.model.FilterState
import com.example.todoreminder.domain.model.Priority
import com.example.todoreminder.domain.model.SortOrder

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterBottomSheet(
    filterState: FilterState,
    categories: List<Category>,
    onFilterChanged: (FilterState) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Фильтры",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Completion toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Показать выполненные")
                Switch(
                    checked = filterState.showCompleted,
                    onCheckedChange = {
                        onFilterChanged(filterState.copy(showCompleted = it))
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Priority filter
            Text(
                text = "Приоритет",
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Priority.entries.forEach { priority ->
                    val selected = priority in filterState.selectedPriorities
                    FilterChip(
                        selected = selected,
                        onClick = {
                            val newSet = if (selected) {
                                filterState.selectedPriorities - priority
                            } else {
                                filterState.selectedPriorities + priority
                            }
                            onFilterChanged(filterState.copy(selectedPriorities = newSet))
                        },
                        label = { Text(priority.label) }
                    )
                }
            }

            // Category filter
            if (categories.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Категории",
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    categories.forEach { category ->
                        val selected = category.id in filterState.selectedCategoryIds
                        FilterChip(
                            selected = selected,
                            onClick = {
                                val newSet = if (selected) {
                                    filterState.selectedCategoryIds - category.id
                                } else {
                                    filterState.selectedCategoryIds + category.id
                                }
                                onFilterChanged(filterState.copy(selectedCategoryIds = newSet))
                            },
                            label = { Text(category.name) }
                        )
                    }
                }
            }

            // Sort order
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Сортировка",
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val sortOptions = listOf(
                    SortOrder.DATE_CREATED_DESC to "Новые",
                    SortOrder.DATE_CREATED_ASC to "Старые",
                    SortOrder.PRIORITY_HIGH_FIRST to "Приоритет",
                    SortOrder.DUE_DATE_ASC to "Срок",
                    SortOrder.ALPHABETICAL to "А-Я"
                )
                sortOptions.forEach { (order, label) ->
                    FilterChip(
                        selected = filterState.sortOrder == order,
                        onClick = {
                            onFilterChanged(filterState.copy(sortOrder = order))
                        },
                        label = { Text(label) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
