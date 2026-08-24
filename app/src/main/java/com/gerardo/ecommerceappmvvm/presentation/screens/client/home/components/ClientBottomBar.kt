package com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientScreen

@Composable
fun ClientBottomBar(navController: NavHostController) {

    val screens = listOf(
        ClientScreen.ProductList,
        ClientScreen.CategoryList,
        ClientScreen.Profile
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState().value //devuelve el navBackStackEntry actual
    val currentDestination = navBackStackEntry?.destination //devuelve el destino actual
    val bottomBarDestination = screens.any { it.route == currentDestination?.route } ///devuelve true si al menos uno de los elementos coincide con la condición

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