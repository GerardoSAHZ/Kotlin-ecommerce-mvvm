package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.profile.ProfileScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.ProfileUpdateScreen

fun NavGraphBuilder.ProfileNavGraph( navController: NavHostController){

    navigation( //agrupa pantallas es como un contenedor de pantallas
        route = Graph.PROFILE,
        startDestination = ProfileScreen.ProfileUpdate.route
    ){
        composable(
            route = ProfileScreen.ProfileUpdate.route,
            arguments = listOf(navArgument("user"){type = NavType.StringType})
        ){
            ProfileUpdateScreen(navController = navController)
        }
        /*
        it.arguments?.getString("user")?.let { data ->
                ProfileUpdateScreen(
                    navController = navController,
                    //userParam = data
                )
            }
         */
    }

}

//Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.