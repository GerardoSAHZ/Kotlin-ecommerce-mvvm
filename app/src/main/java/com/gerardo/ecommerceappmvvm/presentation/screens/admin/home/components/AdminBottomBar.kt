package com.gerardo.ecommerceappmvvm.presentation.screens.admin.home.components

import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.admin.AdminScreen

@Composable
fun AdminBottomBar(navController: NavHostController) {

    val screens = listOf(
        AdminScreen.ProductList,
        AdminScreen.CategoryList,
        AdminScreen.Profile
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState().value //devuelve el navBackStackEntry actual
    val currentDestination = navBackStackEntry?.destination //devuelve el destino actual
    val bottomBarDestination = screens.any { it.route == currentDestination?.route } ///devuelve true si al menos uno de los elementos coincide con la condición

    if (bottomBarDestination) {
       NavigationBar {
            screens.forEach { screen ->
                AdminBottomBarItem(
                    screen = screen,
                    currentDestination = currentDestination,
                    navController = navController
                )
            }
        }
    }
}