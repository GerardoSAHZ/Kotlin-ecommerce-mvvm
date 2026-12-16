package com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientNavItem

@Composable
fun ClientBottomBar(currentDestination: NavDestination?, onItemClick: (ClientNavItem) -> Unit) {
    val screens =
        listOf(
            ClientNavItem.ProductList,
            ClientNavItem.CategoryList,
            ClientNavItem.Profile
        )

    // devuelve true si al menos uno de los elementos coincide con la condición
    val bottomBarDestination =
        screens.any { screen ->
            currentDestination?.hasRoute(screen.route::class) == true
        }

    if (bottomBarDestination) {
        NavigationBar {
            screens.forEach { screen ->
                ClientBottomBarItem(
                    screen = screen,
                    currentDestination = currentDestination,
                    onBarItemClick = { onItemClick(screen) }
                )
            }
        }
    }
}
