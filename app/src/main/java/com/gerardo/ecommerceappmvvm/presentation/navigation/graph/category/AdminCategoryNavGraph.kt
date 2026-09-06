package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.category

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.Graph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category.AdminCategoryScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.AdminCategoryCreateScreen


fun NavGraphBuilder.AdminCategoryNavGraph(navController: NavHostController){
    navigation(
        route = Graph.ADMIN_CATEGORY,
        startDestination = AdminCategoryScreen.CategoryCreate.route
    ){
        composable(route = AdminCategoryScreen.CategoryCreate.route){
            AdminCategoryCreateScreen(navController)
        }
        /*composable(route = AdminCategoryScreen.CategoryUpdate.route){
            AdminCategoryUpdateScreen(navController)
        }*/
    }

}