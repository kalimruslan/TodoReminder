package com.example.todoreminder.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.todoreminder.model.Category

@Composable
fun CategoryChip(
    category: Category,
    modifier: Modifier = Modifier
) {
    val chipColor = try {
        Color(android.graphics.Color.parseColor(category.colorHex))
    } catch (_: Exception) {
        Color.Gray
    }

    AssistChip(
        onClick = {},
        label = { Text(category.name) },
        modifier = modifier,
        leadingIcon = {
            PriorityDot(color = chipColor)
        }
    )
}

@Composable
fun SelectableCategoryChip(
    category: Category,
    selected: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = selected,
        onClick = onToggle,
        label = { Text(category.name) },
        modifier = modifier
    )
}

@Composable
private fun PriorityDot(color: Color) {
    androidx.compose.foundation.Canvas(modifier = Modifier.size(8.dp)) {
        drawCircle(color = color)
    }
}
