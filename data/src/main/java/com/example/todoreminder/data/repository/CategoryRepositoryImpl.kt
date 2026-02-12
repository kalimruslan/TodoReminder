package com.example.todoreminder.data.repository

import com.example.todoreminder.data.local.dao.CategoryDao
import com.example.todoreminder.data.mapper.toDomain
import com.example.todoreminder.data.mapper.toEntity
import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> =
        categoryDao.getAllCategories().map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun insertCategory(category: Category): Long =
        categoryDao.insertCategory(category.toEntity())

    override suspend fun updateCategory(category: Category) =
        categoryDao.updateCategory(category.toEntity())

    override suspend fun deleteCategory(category: Category) =
        categoryDao.deleteCategory(category.toEntity())
}
