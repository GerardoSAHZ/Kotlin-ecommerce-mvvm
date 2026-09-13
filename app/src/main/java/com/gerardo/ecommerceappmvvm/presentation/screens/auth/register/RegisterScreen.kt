package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import android.widget.Toast
import com.gerardo.ecommerceappmvvm.R
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.components.ResourceHandler
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components.RegisterContent

@Composable
fun RegisterScreen(
    onBackClick: () -> Unit,
    onRegisterSuccess: () -> Unit,
    vm: RegisterViewModel = hiltViewModel()
){

    //region variables
    val state = vm.state
    val context = LocalContext.current
    //endregion

    //region efectos secundarios
    LaunchedEffect(key1 = vm.errorMessage) {
        if (vm.errorMessage != ""){
            Toast.makeText(context, vm.errorMessage, Toast.LENGTH_LONG).show()
            vm.errorMessage = ""
        }
    }
    //endregion
    Scaffold(
        topBar = {
            DefaultTopBar(
                title = stringResource(R.string.str_register_topbar),
                upAvailable = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->

        RegisterContent(
            paddingValues  = paddingValues,
            state = state,
            onNameInput = { vm.onNameInput(it) },
            onLastnameInput = { vm.onLastnameInput(it) },
            onEmailInput = { vm.onEmailInput(it) },
            onPhoneInput = { vm.onPhoneInput(it) },
            onPasswordInput = { vm.onPasswordInput(it) },
            onConfirmpasswordInput = { vm.onConfirmpasswordInput(it) },
            isvalidateForm = { vm.isvalidateForm() },
            onRegisterClick = { vm.register() }
        )
    }

    //Register(response = vm.registerResponse, onRegisterSuccess = onRegisterSuccess)
    ResourceHandler(resource = vm.registerResponse, onSuccess = onRegisterSuccess)
}