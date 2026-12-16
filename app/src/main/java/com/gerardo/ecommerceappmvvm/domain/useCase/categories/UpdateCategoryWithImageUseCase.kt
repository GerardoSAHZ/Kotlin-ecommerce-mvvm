package com.gerardo.ecommerceappmvvm.domain.useCase.categories

import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import java.io.File

class UpdateCategoryWithImageUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke(id: String, category: Category, file: File?) =
        categoriesRepository.updateWithImage(id = id, category = category, file)
}
