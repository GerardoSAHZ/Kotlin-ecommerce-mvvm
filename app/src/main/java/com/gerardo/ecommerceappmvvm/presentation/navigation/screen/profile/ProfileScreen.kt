package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.profile

import kotlinx.serialization.Serializable

sealed interface ProfileRoute {
    @Serializable
    data class ProfileUpdate(val user: String) : ProfileRoute
}
