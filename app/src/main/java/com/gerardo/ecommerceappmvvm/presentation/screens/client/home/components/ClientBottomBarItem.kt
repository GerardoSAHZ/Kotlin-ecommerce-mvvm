package com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientNavItem

@Composable
fun RowScope.ClientBottomBarItem( //No permitas que se use en una columna (Column) o suelta por ahí". (RowScope)
    screen: ClientNavItem,
    currentDestination: NavDestination?,
    navController: NavHostController
) {

    NavigationBarItem(
       label = {
           Text(text = screen.title)
       },
        icon = {
            Icon(
                imageVector = screen.icon,
                contentDescription = "Navigation Icon"
            )
        },
        selected = currentDestination?.hierarchy?.any {
            it.hasRoute(screen.route::class)
        } == true,
        onClick = {
            navController.navigate(screen.route){
                popUpTo(navController.graph.startDestinationId){
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    )
}