package com.gerardo.ecommerceappmvvm.presentation.navigation.graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.RolesScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesScreen

fun NavGraphBuilder.RolesNavGraph( navController: NavHostController){

    navigation( //agrupa pantallas
        route = Graph.ROLES,
        startDestination = RolesScreen.Roles.route
    ){
        composable(route = RolesScreen.Roles.route){
            RolesScreen(navController)
        }
    }
}

//Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.