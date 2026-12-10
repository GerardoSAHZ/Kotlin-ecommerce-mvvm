package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.roles

import kotlinx.serialization.Serializable

sealed interface RolesRoute {
    @Serializable
    data object Roles : RolesRoute
}
