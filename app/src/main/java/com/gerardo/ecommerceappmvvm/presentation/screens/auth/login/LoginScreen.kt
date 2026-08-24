package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.widget.Toast
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components.Login
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.auth.AuthScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components.LoginContent

@Composable
fun LoginScreen(navController: NavHostController){

    //region variables
    // Inyectamos el VM una sola vez aquí
    val vm: LoginViewModel = hiltViewModel()
    val state = vm.state
    val context = LocalContext.current
    //endregion

    // Los efectos secundarios (Toasts) se quedan en el nivel superior
    LaunchedEffect(key1 = vm.errorMessage) {
        vm.errorMessage.let{ resId ->
            if (vm.errorMessage.isNotEmpty()){
                Toast.makeText(context, resId, Toast.LENGTH_LONG).show()
                vm.errorMessage = ""
            }
        }
    }
    Scaffold() { paddingValues ->
        // Llamamos al contenido y le pasamos los "cables" (eventos)
        LoginContent(
            paddingValues = paddingValues,
            state = state,
            onEmailChange = { vm.onEmailInput(it) },
            onPasswordChange = { vm.onPasswordInput(it) },
            onLoginClick = { vm.login() },
            onNavigateToRegister = { navController.navigate(AuthScreen.Register.route)}
        )
    }

    Login(navController = navController, vm= vm)
}