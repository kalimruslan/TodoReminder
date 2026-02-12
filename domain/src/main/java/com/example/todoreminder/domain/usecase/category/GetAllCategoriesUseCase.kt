package com.example.todoreminder.domain.usecase.category

import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllCategoriesUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) {
    operator fun invoke(): Flow<List<Category>> =
        categoryRepository.getAllCategories()
}
