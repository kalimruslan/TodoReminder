package com.example.todoreminder.data.local.entity

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "task_category_cross_ref",
    primaryKeys = ["taskId", "categoryId"],
    indices = [Index("categoryId")]
)
data class TaskCategoryCrossRef(
    val taskId: Long,
    val categoryId: Long
)
