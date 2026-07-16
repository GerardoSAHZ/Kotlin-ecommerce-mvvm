package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.AuthScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterViewModel

@Composable
fun Register(navController: NavHostController, vm: RegisterViewModel) {

    when(val response = vm.registerResponse){
        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            LaunchedEffect(Unit) {
                vm.saveSession(response.data)
                navController.navigate(route = AuthScreen.Home.route){
                    popUpTo(AuthScreen.Login.route){
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            }
        }

        is Resource.Failure -> {
            ShowToast(response.message)
        }
        else -> {
            if(response != null)  ShowToast(R.string.str_error_response )
        }
    }
}