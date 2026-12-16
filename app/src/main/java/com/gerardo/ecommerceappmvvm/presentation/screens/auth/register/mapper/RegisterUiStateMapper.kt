package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.mapper

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterUiState

fun RegisterUiState.toUser(): User {
    return User(
        name = name.trim(),
        lastname = lastname.trim(),
        email = email.trim(),
        phone = phone.trim(),
        password = password
    )
}
