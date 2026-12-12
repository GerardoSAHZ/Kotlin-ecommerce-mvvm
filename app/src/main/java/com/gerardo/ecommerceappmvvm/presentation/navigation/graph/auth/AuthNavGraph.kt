package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.auth

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.auth.AuthRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterScreen

// definicion del subgrafo de navegacion(no dibuja ui solo registra rutas y destinos) permite agregar destinos al grafo
fun NavGraphBuilder.authNavGraph(navController: NavHostController) {
    // agrupa pantallas
    navigation<AppGraph.Auth>(
        startDestination = AuthRoute.Login
    ) {
        composable<AuthRoute.Login> { // registro de la view login
            LoginScreen(
                onNavigateToRegister = { navController.navigate(route = AuthRoute.Register) },
                onNavigateToRolesSelection = {
                    navController.navigate(route = AppGraph.Roles) {
                        popUpTo(AppGraph.Auth) { // elimina el grafo de autenticacion
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToSingleRole = {
                    navController.navigate(route = AppGraph.Client) {
                        popUpTo(AppGraph.Auth) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<AuthRoute.Register> {
            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate(route = AppGraph.Client) {
                        popUpTo(AppGraph.Auth) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

// Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.
