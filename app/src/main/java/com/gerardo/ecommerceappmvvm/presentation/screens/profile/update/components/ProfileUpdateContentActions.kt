package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components

data class ProfileUpdateContentActions(
    val onNameInput: (String) -> Unit,
    val onLastnameInput: (String) -> Unit,
    val onPhoneInput: (String) -> Unit,
    val onOpenDialog: () -> Unit,
    val onUpdateClick: () -> Unit
)
