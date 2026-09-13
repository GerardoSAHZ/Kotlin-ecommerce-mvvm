package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.components.RolesContent

@Composable
fun RolesScreen(
    vm: RolesViewModel = hiltViewModel(),
    onRoleClick: (Rol) -> Unit
) {

    val dataUser = vm.authResponse.user

    Scaffold(
        topBar = { DefaultTopBar("Selecciona un rol") }
    ){ paddingValues ->
        RolesContent(
            paddingValues = paddingValues,
            data = dataUser,
            onRoleClick = onRoleClick
        )
    }
}