package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.list.components.AdminCategoryListContent

@Composable
fun AdminCategoryListScreen() {

    Scaffold() { paddingValues ->
        AdminCategoryListContent(paddingValues = paddingValues)
    }
}