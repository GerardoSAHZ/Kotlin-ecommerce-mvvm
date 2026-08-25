package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.roles

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.roles.RolesScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.home.AdminHomeScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.client.home.ClientHomeScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesScreen

fun NavGraphBuilder.RolesNavGraph( navController: NavHostController){

    navigation( //agrupa pantallas es como un contenedor de pantallas
        route = Graph.ROLES,
        startDestination = RolesScreen.Roles.route
    ){
        composable(route = RolesScreen.Roles.route){
            RolesScreen(navController)
        }

        // Aquí defines qué pantalla se carga cuando la ruta es CLIENT
        composable(route = Graph.CLIENT){
            ClientHomeScreen()
        }

        composable(route = Graph.ADMIN){
            AdminHomeScreen()
        }
    }

}

//Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.