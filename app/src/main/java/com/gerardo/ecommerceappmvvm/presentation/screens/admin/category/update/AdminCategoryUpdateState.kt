package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update

import kotlinx.serialization.Serializable

@Serializable
data class AdminCategoryUpdateState(
    val name: String = "",
    val description: String = "",
    val image: String = ""
){

    val isFormValid: Boolean
        get() = name.trim().isNotBlank() && description.trim().isNotBlank()
}
