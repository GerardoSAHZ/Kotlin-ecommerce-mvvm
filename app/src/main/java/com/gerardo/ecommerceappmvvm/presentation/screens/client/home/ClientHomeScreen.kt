package com.gerardo.ecommerceappmvvm.presentation.screens.client.home

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.client.ClientNavGraph
import com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components.ClientBottomBar

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ClientHomeScreen(navController: NavHostController = rememberNavController()) { // rememberNavController crea el controlador. La palabra remember garantiza que este controlador sobreviva a las recomposiciones

    val navBackStackEntry = navController.currentBackStackEntryAsState().value // devuelve el navBackStackEntry actual
    val currentDestination = navBackStackEntry?.destination // devuelve el destino actual

    Scaffold(
        bottomBar = {
            ClientBottomBar(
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
        ClientNavGraph(navController = navController)
    }
}
