package com.gerardo.ecommerceappmvvm.presentation.navigation.screen

sealed class RolesScreen(val route: String) {

    object  Roles: RolesScreen("roles") //es un obj porque puede tener propiedades pero es un singleton

}
//conjunto de pantallas para RolesGraph