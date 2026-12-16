package com.gerardo.ecommerceappmvvm.presentation.navigation
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed interface AppGraph {
    @Serializable
    data object Root : AppGraph

    @Serializable
    data object Auth : AppGraph

    @Serializable
    data object Roles : AppGraph

    @Serializable
    @SerialName(AppRoutes.CLIENT)
    data object Client : AppGraph

    @Serializable
    @SerialName(AppRoutes.ADMIN)
    data object Admin : AppGraph

    @Serializable
    data object Profile : AppGraph

    @Serializable
    data object AdminCategory : AppGraph
}
