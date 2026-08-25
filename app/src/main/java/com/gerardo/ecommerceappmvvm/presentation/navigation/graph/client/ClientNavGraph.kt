package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.client

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.profile.ProfileNavGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.client.categoriy.list.ClientCategoryListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.client.product.list.ClientProductListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.info.ProfileScreen
@Composable
fun ClientNavGraph(navController: NavHostController){

    NavHost( //agrupa pantallas Crea un subgrafo de navegación. Funciona como una "carpeta" o un contenedor dentro de tu mapa general de pantallas.
        navController = navController,
        route = Graph.CLIENT,
        startDestination = ClientScreen.ProductList.route
    ) {

        composable(route = ClientScreen.ProductList.route){
            ClientProductListScreen()
        }

        composable (route = ClientScreen.CategoryList.route){
            ClientCategoryListScreen()
        }

        composable (route = ClientScreen.Profile.route){
            ProfileScreen(navController = navController)
        }
        ProfileNavGraph(navController = navController)
    }
}
