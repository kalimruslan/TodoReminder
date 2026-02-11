package com.example.todoreminder.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.todoreminder.data.local.converter.Converters
import com.example.todoreminder.data.local.dao.CategoryDao
import com.example.todoreminder.data.local.dao.TaskDao
import com.example.todoreminder.data.local.entity.CategoryEntity
import com.example.todoreminder.data.local.entity.TaskCategoryCrossRef
import com.example.todoreminder.data.local.entity.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
        CategoryEntity::class,
        TaskCategoryCrossRef::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TodoReminderDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun categoryDao(): CategoryDao
}
