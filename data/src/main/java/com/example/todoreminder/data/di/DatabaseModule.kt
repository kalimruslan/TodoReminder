package com.example.todoreminder.data.di

import android.content.Context
import androidx.room.Room
import com.example.todoreminder.data.local.TodoReminderDatabase
import com.example.todoreminder.data.local.dao.CategoryDao
import com.example.todoreminder.data.local.dao.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TodoReminderDatabase {
        return Room.databaseBuilder(
            context,
            TodoReminderDatabase::class.java,
            "todo_reminder_db"
        ).build()
    }

    @Provides
    fun provideTaskDao(database: TodoReminderDatabase): TaskDao = database.taskDao()

    @Provides
    fun provideCategoryDao(database: TodoReminderDatabase): CategoryDao = database.categoryDao()
}
