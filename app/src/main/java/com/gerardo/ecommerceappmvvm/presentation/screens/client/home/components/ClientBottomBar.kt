package com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientNavItem

@Composable
fun ClientBottomBar(navController: NavHostController) {

    val screens = listOf(
        ClientNavItem.ProductList,
        ClientNavItem.CategoryList,
        ClientNavItem.Profile
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState().value //devuelve el navBackStackEntry actual
    val currentDestination = navBackStackEntry?.destination //devuelve el destino actual
    val bottomBarDestination = screens.any { screen ->
        currentDestination?.hasRoute(screen.route::class) == true
    } ///devuelve true si al menos uno de los elementos coincide con la condición

    if (bottomBarDestination) {
       NavigationBar {
            screens.forEach { screen ->
                ClientBottomBarItem(
                    screen = screen,
                    currentDestination = currentDestination,
                    navController = navController
                )
            }
        }
    }
}