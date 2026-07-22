package com.gerardo.ecommerceappmvvm.presentation.navigation.graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.AuthScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.home.AdminHomeScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.client.home.ClientHomeScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesScreen

//definicion del subgrafo de navegacion(no dibuja ui solo registra rutas y destinos) permite agregar destinos al grafo
fun NavGraphBuilder.authNavGraph( navController: NavHostController){

    navigation( //agrupa pantallas
        route = Graph.AUTH,
        startDestination = AuthScreen.Login.route
    ){
        composable(route = AuthScreen.Login.route){ //registro de la view login
            LoginScreen(navController)
        }

        composable(route = AuthScreen.Register.route){
            RegisterScreen(navController)
        }

        composable(route = AuthScreen.Roles.route){
            RolesScreen(navController)
        }
        composable(route = AuthScreen.AdminHome.route){
            AdminHomeScreen(navController)
        }
        composable(route = AuthScreen.ClientHome.route){
            ClientHomeScreen(navController)
        }
    }
}

//Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.