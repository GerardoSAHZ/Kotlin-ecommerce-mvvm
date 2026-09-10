package com.gerardo.ecommerceappmvvm.domain.useCase.categories

import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository

class GetCategoriesUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke() = categoriesRepository.getCategories()
}
