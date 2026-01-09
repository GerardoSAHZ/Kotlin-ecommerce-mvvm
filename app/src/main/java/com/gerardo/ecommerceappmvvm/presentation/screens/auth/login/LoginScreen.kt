package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components.LoginContent

@Composable
fun LoginScreen(){

    Scaffold() { paddingValues ->
        LoginContent(paddingValues)
    }
}