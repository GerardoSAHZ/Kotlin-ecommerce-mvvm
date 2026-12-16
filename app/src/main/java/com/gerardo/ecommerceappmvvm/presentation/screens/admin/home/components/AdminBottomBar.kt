package com.gerardo.ecommerceappmvvm.presentation.screens.admin.home.components

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.admin.AdminNavItem

@Composable
fun AdminBottomBar(currentDestination: NavDestination?, onItemClick: (AdminNavItem) -> Unit) {
    val screens =
        listOf(
            AdminNavItem.ProductList,
            AdminNavItem.CategoryList,
            AdminNavItem.Profile
        )

    // /devuelve true si al menos uno de los elementos coincide con la condición
    val bottomBarDestination =
        screens.any { screen ->
            currentDestination?.hasRoute(screen.route::class) == true
        }

    if (bottomBarDestination) {
        NavigationBar {
            screens.forEach { screen ->
                AdminBottomBarItem(
                    screen = screen,
                    currentDestination = currentDestination,
                    onBarItemClick = { onItemClick(screen) }
                )
            }
        }
    }
}
