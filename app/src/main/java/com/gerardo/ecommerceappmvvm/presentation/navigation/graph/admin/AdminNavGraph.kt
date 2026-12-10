package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.admin

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.category.AdminCategoryNavGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.graph.profile.ProfileNavGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.admin.AdminRoute
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category.AdminCategoryRoute
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.profile.ProfileRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.AdminCategoryListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.product.list.AdminProductListScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.info.ProfileScreen

@Composable
fun AdminNavGraph(navController: NavHostController) {
    NavHost( // agrupa pantallas Crea un subgrafo de navegación. Funciona como una "carpeta" o un contenedor dentro de tu mapa general de pantallas.
        navController = navController,
        startDestination = AdminRoute.ProductList
    ) {
        composable<AdminRoute.ProductList> {
            AdminProductListScreen()
        }

        composable<AdminRoute.CategoryList> {
            AdminCategoryListScreen(
                onAddCategoryClick = {
                    navController.navigate(AppGraph.AdminCategory)
                },
                onEditClick = { category ->
                    navController.navigate(route = AdminCategoryRoute.CategoryUpdate(category = category))
                }
            )
        }

        composable<AdminRoute.Profile> {
            ProfileScreen(onUpdateProfileClick = { userJson ->
                navController.navigate(route = ProfileRoute.ProfileUpdate(user = userJson))
            })
        }
        ProfileNavGraph(navController = navController)
        AdminCategoryNavGraph(navController = navController)
    }
}
