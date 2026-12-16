package com.gerardo.ecommerceappmvvm.domain.useCase.categories

import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository

class UpdateCategoryUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke(id: String, category: Category) = categoriesRepository.update(id = id, category = category)
}
