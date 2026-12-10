package com.gerardo.ecommerceappmvvm.domain.useCase.categories

import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import java.io.File

class CreateCategoryUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke(category: Category, file: File?) = categoriesRepository.create(category, file)
}
