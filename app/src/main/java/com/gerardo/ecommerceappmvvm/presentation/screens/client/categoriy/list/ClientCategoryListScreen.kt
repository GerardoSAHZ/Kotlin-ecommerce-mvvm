package com.gerardo.ecommerceappmvvm.presentation.screens.client.categoriy.list

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.gerardo.ecommerceappmvvm.presentation.screens.client.categoriy.list.components.ClientCategoryListContent

@Composable
fun ClientCategoryListScreen() {
    Scaffold { paddingValues ->
        ClientCategoryListContent(paddingValues = paddingValues)
    }
}
