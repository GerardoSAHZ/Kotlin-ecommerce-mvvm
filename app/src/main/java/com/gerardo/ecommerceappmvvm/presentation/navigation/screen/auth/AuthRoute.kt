package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.auth

import kotlinx.serialization.Serializable

sealed interface AuthRoute {
    @Serializable
    data object Login : AuthRoute

    @Serializable
    data object Register : AuthRoute
}
