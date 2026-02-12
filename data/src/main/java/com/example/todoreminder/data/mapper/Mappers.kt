package com.example.todoreminder.data.mapper

import com.example.todoreminder.data.local.entity.CategoryEntity
import com.example.todoreminder.data.local.entity.TaskEntity
import com.example.todoreminder.data.local.relation.TaskWithCategories
import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.model.Task

fun TaskWithCategories.toDomain(): Task = Task(
    id = task.id,
    title = task.title,
    description = task.description,
    isCompleted = task.isCompleted,
    priority = task.priority,
    createdAt = task.createdAt,
    dueDate = task.dueDate,
    reminderDateTime = task.reminderDateTime,
    isReminderSet = task.isReminderSet,
    categories = categories.map { it.toDomain() }
)

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    priority = priority,
    createdAt = createdAt,
    dueDate = dueDate,
    reminderDateTime = reminderDateTime,
    isReminderSet = isReminderSet
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    priority = priority,
    createdAt = createdAt,
    dueDate = dueDate,
    reminderDateTime = reminderDateTime,
    isReminderSet = isReminderSet
)

fun CategoryEntity.toDomain(): Category = Category(
    id = id,
    name = name,
    colorHex = colorHex
)

fun Category.toEntity(): CategoryEntity = CategoryEntity(
    id = id,
    name = name,
    colorHex = colorHex
)
