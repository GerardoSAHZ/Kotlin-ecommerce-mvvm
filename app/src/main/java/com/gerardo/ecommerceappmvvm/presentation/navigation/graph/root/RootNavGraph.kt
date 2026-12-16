package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.root

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.auth.authNavGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.roles.rolesNavGraph

// definicion del grafo principal RootNavGraph
@Composable
fun RootNavGraph(navController: NavHostController) {
    // es el contenedor
    NavHost(
        navController = navController,
        startDestination = AppGraph.Auth
    ) {
        // inyeccion del subgrafo (solo se declara la navegacion)
        // Registra un subgrafo dentro del grafo raíz para agrupar views relacionadas con auth
        authNavGraph(navController = navController)
        rolesNavGraph(navController = navController)
    }
}
