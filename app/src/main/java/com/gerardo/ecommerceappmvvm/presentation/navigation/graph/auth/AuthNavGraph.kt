package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.auth

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.auth.AuthRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterScreen

//definicion del subgrafo de navegacion(no dibuja ui solo registra rutas y destinos) permite agregar destinos al grafo
fun NavGraphBuilder.authNavGraph( navController: NavHostController){

    navigation<AppGraph.Auth>( //agrupa pantallas
        startDestination = AuthRoute.Login
    ){
        composable<AuthRoute.Login>{ //registro de la view login
            LoginScreen(navController)
        }

        composable<AuthRoute.Register>{
            RegisterScreen(navController)
        }

    }
}

//Si una función opera principalmente sobre un objeto y se usa dentro de su scope → debe ser una extension function.