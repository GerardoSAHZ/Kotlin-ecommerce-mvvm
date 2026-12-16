package com.gerardo.ecommerceappmvvm.domain.useCase.categories

import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository

class DeleteCategoryUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke(id: String) = categoriesRepository.delete(id = id)
}
