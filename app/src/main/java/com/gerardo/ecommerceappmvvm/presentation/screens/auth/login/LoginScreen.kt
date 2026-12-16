package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.widget.Toast
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components.LoginContent
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components.LoginContentActions
import com.gerardo.ecommerceappmvvm.presentation.util.ObserveAsEvents

@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToRolesSelection: () -> Unit,
    onNavigateToSingleRole: () -> Unit,
    vm: LoginViewModel = hiltViewModel()
) {
    //region variables
    val state by vm.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    //endregion

    ObserveAsEvents(flow = vm.eventFlow) { event ->
        when (event) {
            is LoginEvent.NavigateToRolesSelection -> {
                onNavigateToRolesSelection()
            }

            is LoginEvent.NavigateToSingleRole -> {
                onNavigateToSingleRole()
            }

            is LoginEvent.ShowErrorRes -> {
                Toast.makeText(context, event.messageResId, Toast.LENGTH_LONG).show()
            }
            is LoginEvent.ShowError -> {
                Toast.makeText(context, event.message, Toast.LENGTH_LONG).show()
            }
        }
    }
    Scaffold { paddingValues ->
        LoginContent(
            paddingValues = paddingValues,
            state = state,
            actions =
            LoginContentActions(
                onEmailChange = vm::onEmailInput,
                onPasswordChange = vm::onPasswordInput,
                onLoginClick = vm::login,
                onNavigateToRegister = onNavigateToRegister
            )
        )
    }
}
