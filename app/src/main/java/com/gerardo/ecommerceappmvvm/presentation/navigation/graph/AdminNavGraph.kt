package com.gerardo.ecommerceappmvvm.presentation.navigation.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.AdminScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.AdminCategoryListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.product.list.AdminProductListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.info.ProfileScreen
@Composable
fun AdminNavGraph(navController: NavHostController){

    NavHost( //agrupa pantallas Crea un subgrafo de navegación. Funciona como una "carpeta" o un contenedor dentro de tu mapa general de pantallas.
        navController = navController,
        route = Graph.ADMIN,
        startDestination = AdminScreen.ProductList.route
    ) {

        composable(route = AdminScreen.ProductList.route){
            AdminProductListScreen()
        }

        composable (route = AdminScreen.CategoryList.route){
            AdminCategoryListScreen()
        }

        composable (route = AdminScreen.Profile.route){
            ProfileScreen(navController = navController)
        }
    }
}