package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category


sealed class AdminCategoryScreen(val route: String) {

    object  CategoryCreate: AdminCategoryScreen("admin/category/create")
    object  CategoryUpdate: AdminCategoryScreen("category/update/{id}")
}