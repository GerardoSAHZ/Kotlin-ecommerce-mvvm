package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import com.gerardo.ecommerceappmvvm.domain.model.Rol

data class RolesUiState(
    val roles: List<Rol> = emptyList(),
    val isLoading: Boolean = true
)
