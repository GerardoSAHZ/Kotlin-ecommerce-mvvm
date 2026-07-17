package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.AuthScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginViewModel

@Composable
fun Login(navController: NavHostController, vm: LoginViewModel) {

    when (val response = vm.loginResponse) {

        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            LaunchedEffect(Unit) {
                vm.saveSession(response.data)
                if (response.data.user?.roles!!.size > 1){ //tiene mas de un rol
                    navController.navigate(route = AuthScreen.Roles.route){
                        popUpTo(AuthScreen.Login.route){ //elimina la pantalla de login
                            inclusive = true//elimina la pantalla de login
                        }
                        launchSingleTop = true
                    }
                }else{ //tiene solo un rol
                    navController.navigate(route = AuthScreen.Home.route){
                        popUpTo(AuthScreen.Login.route){
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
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

