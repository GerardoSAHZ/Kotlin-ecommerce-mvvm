package com.gerardo.ecommerceappmvvm.presentation.navigation.screen

sealed class AuthScreen(val route: String) {

    object  Login: AuthScreen("login")
    object  Register: AuthScreen("register")
    object  Home: AuthScreen("home")
}
//conjunto de pantallas para AuthGraph