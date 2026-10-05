package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

import com.gerardo.ecommerceappmvvm.domain.model.Category

data class AdminCategoryUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isDeleting: Boolean = false
)
