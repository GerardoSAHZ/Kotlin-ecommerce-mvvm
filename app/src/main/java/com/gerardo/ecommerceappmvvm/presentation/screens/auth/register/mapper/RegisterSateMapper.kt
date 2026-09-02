package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.mapper

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterState

fun RegisterState.toUser(): User {
    return User( //solo se enviaran los campos que sean obligatorios
        name = name,
        lastname = lastname,
        email = email,
        phone = phone,
        password = password
    )
}