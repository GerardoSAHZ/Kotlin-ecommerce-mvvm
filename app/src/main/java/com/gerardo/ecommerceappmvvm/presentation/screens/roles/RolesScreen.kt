package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.RolesScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.components.RolesContent

@Composable
fun RolesScreen(navController: NavHostController) {

    val vm: RolesViewModel = hiltViewModel()
    val dataUser = vm.authResponse.user

    Scaffold(
        topBar = { DefaultTopBar("Selecciona un rol") }
    ){ paddingValues ->
        RolesContent(
            paddingValues = paddingValues,
            data = dataUser,
            onRoleClick = { rol ->
                navController.navigate(route = rol.route){
                    popUpTo(route = RolesScreen.Roles.route){
                        inclusive = true
                    }
                }
            } )
    }
}