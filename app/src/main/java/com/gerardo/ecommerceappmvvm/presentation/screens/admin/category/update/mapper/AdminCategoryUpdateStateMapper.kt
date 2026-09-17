package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.mapper

import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.AdminCategoryCreateState

fun AdminCategoryCreateState.toCategory(): Category{
    return Category(
        name = name,
        description = description
    )
}