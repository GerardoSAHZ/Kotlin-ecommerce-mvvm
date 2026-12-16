package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

sealed class AdminCategoryEvent {
    data class ShowToast(val message: String) : AdminCategoryEvent()

    data class NavigateToEdit(val id: String) : AdminCategoryEvent()

    object CategoryDeletedSuccessfully : AdminCategoryEvent()
}
