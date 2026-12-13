package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components

data class LoginContentActions(
    val onEmailChange: (String) -> Unit,
    val onPasswordChange: (String) -> Unit,
    val onLoginClick: () -> Unit,
    val onNavigateToRegister: () -> Unit
)
