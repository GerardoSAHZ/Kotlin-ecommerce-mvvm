package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

sealed interface ClientRoute {
    @Serializable
    data object CategoryList : ClientRoute

    @Serializable
    data object ProductList : ClientRoute

    @Serializable
    data object Profile : ClientRoute
}

sealed class ClientNavItem(
    val route: ClientRoute,
    val title: String,
    val icon: ImageVector
) {
    object CategoryList : ClientNavItem(
        route = ClientRoute.CategoryList,
        title = "Categorias",
        icon = Icons.AutoMirrored.Filled.List
    )

    object ProductList : ClientNavItem(
        route = ClientRoute.ProductList,
        title = "Productos",
        icon = Icons.Default.ThumbUp
    )

    object Profile : ClientNavItem(
        route = ClientRoute.Profile,
        title = "Perfil",
        icon = Icons.Default.Person
    )

    /*object ShopingCart : ClientNavItem(
        route = ClientRoute.ShoppingCart,
        title = "ShoppingCart",
        icon = Icons.AutoMirrored.Filled.List)*/
}
