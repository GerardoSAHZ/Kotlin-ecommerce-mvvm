package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.roles

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.roles.RolesRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.home.AdminHomeScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.client.home.ClientHomeScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesScreen

fun NavGraphBuilder.rolesNavGraph(navController: NavHostController) {
    navigation<AppGraph.Roles>(
        startDestination = RolesRoute.Roles
    ) {
        composable<RolesRoute.Roles> {
            RolesScreen(
                onNavigateToRole = { destination ->
                    navController.navigate(route = destination) {
                        popUpTo(route = AppGraph.Roles) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToAuth = {
                    navController.navigate(route = AppGraph.Auth) {
                        popUpTo(route = AppGraph.Roles) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        // Aquí defines qué pantalla se carga cuando la ruta es CLIENT
        composable<AppGraph.Client> {
            ClientHomeScreen()
        }

        composable<AppGraph.Admin> {
            AdminHomeScreen()
        }
    }
}

// Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.
