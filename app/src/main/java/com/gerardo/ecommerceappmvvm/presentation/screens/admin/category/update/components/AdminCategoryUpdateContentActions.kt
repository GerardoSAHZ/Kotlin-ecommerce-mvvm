package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.components

data class AdminCategoryUpdateContentActions(
    val onUpdateClick: () -> Unit,
    val onNameInput: (String) -> Unit,
    val onDescriptionInput: (String) -> Unit,
    val onOpenDialog: () -> Unit
)
