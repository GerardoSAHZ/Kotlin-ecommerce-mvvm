package com.gerardo.ecommerceappmvvm.presentation.navigation.graph.category

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category.AdminCategoryRoute
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.AdminCategoryCreateScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.AdminCategoryUpdateScreen

fun NavGraphBuilder.AdminCategoryNavGraph(navController: NavHostController) {
    navigation<AppGraph.AdminCategory>(
        startDestination = AdminCategoryRoute.CategoryCreate
    ) {
        composable<AdminCategoryRoute.CategoryCreate> { // route = AdminCategoryScreen.CategoryCreate.route
            AdminCategoryCreateScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable<AdminCategoryRoute.CategoryUpdate> {
            AdminCategoryUpdateScreen(onBackClick = { navController.popBackStack() })
        }
    }
}
