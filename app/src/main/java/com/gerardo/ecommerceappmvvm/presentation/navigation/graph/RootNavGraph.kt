package com.gerardo.ecommerceappmvvm.presentation.navigation.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph

//definicion del grafo principal RootNavGraph
@Composable
fun RootNavGraph(navController: NavHostController){

    NavHost( //es el contenedor
        navController = navController,
        route = Graph.ROOT,
        startDestination = Graph.AUTH
    ) {

        //inyeccion del subgrafo (solo se declara la navegacion)
        //Registra un subgrafo dentro del grafo raíz para agrupar views relacionadas con auth
        authNavGraph(navController = navController)
        RolesNavGraph(navController = navController)
    }
}