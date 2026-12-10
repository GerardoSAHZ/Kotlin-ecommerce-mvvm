package com.gerardo.ecommerceappmvvm.presentation.screens.admin.home

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.admin.AdminNavGraph
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.home.components.AdminBottomBar

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AdminHomeScreen(navController: NavHostController = rememberNavController()) {
    val navBackStackEntry = navController.currentBackStackEntryAsState().value // devuelve el navBackStackEntry actual
    val currentDestination = navBackStackEntry?.destination // devuelve el destino actual

    Scaffold(
        bottomBar = {
            AdminBottomBar(
                onItemClick = { screen ->
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                currentDestination = currentDestination
            )
        }
    ) {
        AdminNavGraph(navController = navController)
    }
}
