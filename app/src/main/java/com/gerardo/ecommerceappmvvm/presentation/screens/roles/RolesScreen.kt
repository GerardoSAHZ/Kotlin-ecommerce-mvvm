package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.activity.compose.BackHandler
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.components.RolesContent
import com.gerardo.ecommerceappmvvm.presentation.util.ObserveAsEvents
import kotlinx.coroutines.launch

@Composable
fun RolesScreen(onNavigateToRole: (AppGraph) -> Unit, onNavigateToAuth: () -> Unit, vm: RolesViewModel = hiltViewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showSessionDialog by rememberSaveable { mutableStateOf(false) }

    ObserveAsEvents(flow = vm.eventFlow) { event ->
        when (event) {
            is RolesEvent.NavigateToRole -> onNavigateToRole(event.destination)
            is RolesEvent.SessionUnavailable -> showSessionDialog = true
            is RolesEvent.ShowErrorRes ->
                scope.launch {
                    snackbarHostState.showSnackbar(context.getString(event.messageResId))
                }
        }
    }

    if (showSessionDialog) {
        // La sesión es obligatoria: Back no debe cerrar el diálogo ni salir del flujo.
        BackHandler(enabled = true) { }
        AlertDialog(
            // La sesión es obligatoria: no se puede cerrar sin salir hacia el login.
            onDismissRequest = {},
            properties =
            DialogProperties(
                dismissOnBackPress = false,
                dismissOnClickOutside = false
            ),
            title = { Text(stringResource(R.string.str_session_error_title)) },
            text = { Text(stringResource(R.string.str_session_error)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showSessionDialog = false
                        onNavigateToAuth()
                    }
                ) {
                    Text(stringResource(R.string.str_accept))
                }
            }
        )
    }

    Scaffold(
        topBar = { DefaultTopBar(stringResource(R.string.str_select_role_title)) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        RolesContent(
            paddingValues = paddingValues,
            state = state,
            onRoleClick = vm::onRoleClick
        )
    }
}
