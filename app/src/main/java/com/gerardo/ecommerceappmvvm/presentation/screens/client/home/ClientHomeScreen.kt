package com.gerardo.ecommerceappmvvm.presentation.screens.client.home

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.client.ClientNavGraph
import com.gerardo.ecommerceappmvvm.presentation.screens.client.home.components.ClientBottomBar

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ClientHomeScreen(navController: NavHostController = rememberNavController()) {  //rememberNavController crea el controlador. La palabra remember garantiza que este controlador sobreviva a las recomposiciones

    Scaffold(
        bottomBar = {
            ClientBottomBar(navController = navController)
        }
    ){
        ClientNavGraph(navController = navController)
    }
}