package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun RegisterScreen(){

    Scaffold() { paddingValues ->
        Text(
            text = "REGISTER SCREEN",
            modifier = Modifier.padding(paddingValues = paddingValues)
        )
    }
}