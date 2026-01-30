package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

data class LoginState(
    val email: String = "",
    val password: String = "",
    val errorResId: Int? = null

)
