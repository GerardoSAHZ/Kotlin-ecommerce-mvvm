package com.gerardo.ecommerceappmvvm.presentation.navigation.screen.category
import kotlinx.serialization.Serializable

sealed interface AdminCategoryRoute { // Se usa el sufijo Route para dejar claro que son destinos de navegación

    @Serializable
    data object CategoryCreate : AdminCategoryRoute

    @Serializable
    data class CategoryUpdate(val category: String) : AdminCategoryRoute
}
/*sealed class AdminCategoryScreen(val route: String) {

    object  CategoryCreate: AdminCategoryScreen("admin/category/create")
    object  CategoryUpdate: AdminCategoryScreen("category/update/{id}")
}*/
