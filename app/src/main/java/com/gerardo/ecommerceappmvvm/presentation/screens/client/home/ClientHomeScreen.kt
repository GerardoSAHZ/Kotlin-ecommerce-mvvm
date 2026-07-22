package com.gerardo.ecommerceappmvvm.presentation.screens.client.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun ClientHomeScreen(navController: NavHostController) {

    Scaffold(){ paddingValues ->
        Text(
            modifier = Modifier.padding(paddingValues = paddingValues),
            text = "ClientHomeScreen")
    }
}