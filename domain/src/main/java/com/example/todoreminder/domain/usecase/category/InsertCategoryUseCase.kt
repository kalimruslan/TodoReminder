package com.example.todoreminder.domain.usecase.category

import com.example.todoreminder.domain.model.Category
import com.example.todoreminder.domain.repository.CategoryRepository
import javax.inject.Inject

class InsertCategoryUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) {
    suspend operator fun invoke(category: Category): Long =
        categoryRepository.insertCategory(category)
}
