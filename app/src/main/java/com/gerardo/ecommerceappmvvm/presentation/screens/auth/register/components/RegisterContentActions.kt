package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components

data class RegisterContentActions(
    val onNameInput: (String) -> Unit,
    val onLastnameInput: (String) -> Unit,
    val onEmailInput: (String) -> Unit,
    val onPhoneInput: (String) -> Unit,
    val onPasswordInput: (String) -> Unit,
    val onConfirmPasswordInput: (String) -> Unit,
    val onRegisterClick: () -> Unit
)
