package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

data class RegisterUiState(
    val name: String = "",
    val lastname: String = "",
    val email: String = "",
    val phone: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val nameErrorResId: Int? = null,
    val lastnameErrorResId: Int? = null,
    val emailErrorResId: Int? = null,
    val phoneErrorResId: Int? = null,
    val passwordErrorResId: Int? = null,
    val confirmPasswordErrorResId: Int? = null
)
