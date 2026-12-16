package com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientNavItem

// No permitir uso fuera de un RowScope (p. ej. Column).
@Composable
fun RowScope.ClientBottomBarItem(screen: ClientNavItem, currentDestination: NavDestination?, onBarItemClick: () -> Unit) {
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
        selected =
        currentDestination?.hierarchy?.any {
            it.hasRoute(screen.route::class)
        } == true,
        onClick = {
            onBarItemClick()
        }
    )
}
