package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create

data class AdminCategoryCreateState(
    val name: String = "",
    val description: String = "",
    val image: String = ""
) {
    val isFormValid: Boolean
        get() = name.trim().isNotBlank() && description.trim().isNotBlank()
}
