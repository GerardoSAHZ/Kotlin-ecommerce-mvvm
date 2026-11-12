package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val emailErrorResId: Int? = null,
    val passwordErrorResId: Int? = null,
)
