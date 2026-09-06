package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category


sealed class CategoryScreen(val route: String) {
    object  CategoryCreate: CategoryScreen("category/create")
    object  CategoryUpdate: CategoryScreen("category/update/{id}")
}