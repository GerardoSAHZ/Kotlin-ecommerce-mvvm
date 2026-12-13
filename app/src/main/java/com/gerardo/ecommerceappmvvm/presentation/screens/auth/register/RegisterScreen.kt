package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import android.widget.Toast
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components.RegisterContent
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components.RegisterContentActions
import com.gerardo.ecommerceappmvvm.presentation.util.ObserveAsEvents

@Composable
fun RegisterScreen(onBackClick: () -> Unit, onRegisterSuccess: () -> Unit, vm: RegisterViewModel = hiltViewModel()) {
    //region variables
    val state by vm.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    //endregion

    //region efectos secundarios
    ObserveAsEvents(flow = vm.eventFlow) { event ->

        when (event) {
            RegisterEvent.RegisterSuccess -> onRegisterSuccess()
            is RegisterEvent.ShowError -> Toast.makeText(context, event.message, Toast.LENGTH_LONG).show()
            is RegisterEvent.ShowErrorRes -> Toast.makeText(context, event.messageResId, Toast.LENGTH_LONG).show()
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
            paddingValues = paddingValues,
            state = state,
            actions =
            RegisterContentActions(
                onNameInput = vm::onNameInput,
                onLastnameInput = vm::onLastnameInput,
                onEmailInput = vm::onEmailInput,
                onPhoneInput = vm::onPhoneInput,
                onPasswordInput = vm::onPasswordInput,
                onConfirmPasswordInput = vm::onConfirmPasswordInput,
                onRegisterClick = vm::register
            )
        )
    }
}
