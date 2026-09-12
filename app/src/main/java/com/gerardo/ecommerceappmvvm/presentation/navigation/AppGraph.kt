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
    @SerialName("client_graph")
    data object Client : AppGraph

    @Serializable
    @SerialName("admin_graph")
    data object Admin : AppGraph

    @Serializable
    data object Profile : AppGraph

    @Serializable
    data object AdminCategory : AppGraph
}