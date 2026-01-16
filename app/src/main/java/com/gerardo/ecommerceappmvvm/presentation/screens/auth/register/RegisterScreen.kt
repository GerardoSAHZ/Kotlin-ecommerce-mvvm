package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import com.gerardo.ecommerceappmvvm.R
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components.RegisterContent

@Composable
fun RegisterScreen(navController: NavHostController){

    Scaffold(
        topBar = {
            DefaultTopBar(
                title = stringResource(R.string.str_register_topbar),
                upAvailable = true,
                onBackClick = { navController.popBackStack() }
            )
        }
    ) { paddingValues ->
        RegisterContent(paddingValues)
    }
}