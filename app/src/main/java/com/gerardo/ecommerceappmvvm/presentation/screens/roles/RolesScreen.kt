package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.components.RolesContent

@Composable
fun RolesScreen(navController: NavHostController) {

    Scaffold(){ paddingValues ->

        RolesContent(paddingValues = paddingValues)
    }
}