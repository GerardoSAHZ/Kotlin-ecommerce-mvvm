package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.client

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.profile.profileNavGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.client.ClientRoute
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.profile.ProfileRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.client.categoriy.list.ClientCategoryListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.client.product.list.ClientProductListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.info.ProfileScreen

@Composable
fun ClientNavGraph(navController: NavHostController) {
    // Subgrafo de navegación: contenedor de pantallas client dentro del mapa general.
    NavHost(
        navController = navController,
        startDestination = ClientRoute.ProductList
    ) {
        composable<ClientRoute.ProductList> {
            ClientProductListScreen()
        }

        composable<ClientRoute.CategoryList> {
            ClientCategoryListScreen()
        }

        composable<ClientRoute.Profile> {
            ProfileScreen(onUpdateProfileClick = { userJson ->
                navController.navigate(route = ProfileRoute.ProfileUpdate(user = userJson))
            })
        }
        profileNavGraph(navController = navController)
    }
}
