package com.gerardo.ecommerceappmvvm.presentation.screens.client.categoriy.list

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import com.gerardo.ecommerceappmvvm.presentation.screens.client.categoriy.list.components.ClientCategoryListContent

@Composable
fun ClientCategoryListScreen() {

    Scaffold() { paddingValues ->
        ClientCategoryListContent(paddingValues = paddingValues)
    }
}