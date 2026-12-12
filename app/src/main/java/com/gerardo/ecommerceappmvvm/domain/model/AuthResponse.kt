package com.gerardo.ecommerceappmvvm.domain.model

data class AuthResponse(
    val user: User? = null,
    val accessToken: String? = null,
    val refreshToken: String? = null
)
