package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.components

data class AdminCategoryCreateContentActions(
    val onCreateClick: () -> Unit,
    val onNameInput: (String) -> Unit,
    val onDescriptionInput: (String) -> Unit,
    val onOpenDialog: () -> Unit
)
