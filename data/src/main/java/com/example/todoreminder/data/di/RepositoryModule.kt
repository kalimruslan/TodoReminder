package com.example.todoreminder.data.di

import com.example.todoreminder.data.repository.CategoryRepositoryImpl
import com.example.todoreminder.data.repository.TaskRepositoryImpl
import com.example.todoreminder.domain.repository.CategoryRepository
import com.example.todoreminder.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository
}
