package com.gerardo.ecommerceappmvvm.presentation.screens.client.product.list

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import com.gerardo.ecommerceappmvvm.presentation.screens.client.product.list.components.ClientProductListContent

@Composable
fun ClientProductListScreen() {

    Scaffold() { paddingValues ->

        ClientProductListContent(paddingValues = paddingValues)
    }
}