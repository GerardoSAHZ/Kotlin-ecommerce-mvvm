package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.admin

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

// 1. Las rutas puras para Navigation
sealed interface AdminRoute {

    @Serializable
    data object CategoryList : AdminRoute

    @Serializable
    data object ProductList : AdminRoute

    @Serializable
    data object Profile : AdminRoute
}
sealed class AdminNavItem( //2. Los items de navegación
    val route: AdminRoute,
    val title: String,
    val icon: ImageVector
) {

    data object CategoryList : AdminNavItem(
        route = AdminRoute.CategoryList,
        title = "Categorias",
        icon = Icons.AutoMirrored.Filled.List
    )

    object ProductList : AdminNavItem(
        route = AdminRoute.ProductList,
        title = "Productos",
        icon = Icons.Default.ThumbUp
    )

    object Profile : AdminNavItem(
        route = AdminRoute.Profile,
        title = "Perfil",
        icon = Icons.Default.Person
    )


    /*object ShopingCart : AdminNavItem(
        route = AdminRoute.ShoppingCart,
        title = "ShoppingCart",
        icon = Icons.AutoMirrored.Filled.List)*/
}