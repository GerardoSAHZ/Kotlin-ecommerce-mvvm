package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.widget.Toast
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.presentation.components.ResourceHandler
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components.LoginContent

@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToRolesSelection: () -> Unit,
    onNavigateToSingleRole: () -> Unit,
    vm: LoginViewModel = hiltViewModel()
){

    //region variables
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
            onNavigateToRegister = { onNavigateToRegister() }
        )
    }

    /*Login(
        loginResponse = vm.loginResponse,
        onNavigateToRolesSelection = { onNavigateToRolesSelection() },
        onNavigateToSingleRole = { onNavigateToSingleRole() }
    )*/

    ResourceHandler(
        resource = vm.loginResponse,
        successComponent = { loginResponse ->
            val rolesCount = loginResponse.user?.roles?.size ?: 0 // Manejo seguro de nulos sin !!
            if (rolesCount > 1){ //tiene mas de un rol
                onNavigateToRolesSelection()
            }else{ //tiene solo un rol
                onNavigateToSingleRole()
            }
        }
    )
}