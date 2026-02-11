package com.example.todoreminder.data.local.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.todoreminder.data.local.entity.CategoryEntity
import com.example.todoreminder.data.local.entity.TaskCategoryCrossRef
import com.example.todoreminder.data.local.entity.TaskEntity

data class TaskWithCategories(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = TaskCategoryCrossRef::class,
            parentColumn = "taskId",
            childColumn = "categoryId"
        )
    )
    val categories: List<CategoryEntity>
)
