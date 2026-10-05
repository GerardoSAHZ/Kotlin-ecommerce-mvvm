package com.gerardo.ecommerceappmvvm.domain.useCase.categories

import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository

class GetCategoriesUseCase(private val categoriesRepository: CategoriesRepository) {
    operator fun invoke() = categoriesRepository.getCategories()
}
