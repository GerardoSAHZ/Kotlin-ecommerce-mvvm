package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.profile.ProfileRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.ProfileUpdateScreen

fun NavGraphBuilder.profileNavGraph(navController: NavHostController) {
    // agrupa pantallas: contenedor de pantallas de perfil
    navigation<AppGraph.Profile>(
        startDestination = ProfileRoute.ProfileUpdate(user = "")
    ) {
        composable<ProfileRoute.ProfileUpdate> { backStackEntry ->
            // Extrae automáticamente el objeto 'user' de forma tipada
            // val route: ProfileRoute.ProfileUpdate = backStackEntry.toRoute()
            // val userJsonString = route.user
            ProfileUpdateScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

// Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.
