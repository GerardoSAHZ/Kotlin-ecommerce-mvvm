package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class RolesViewModel @Inject constructor(private val authUseCase: AuthUseCase): ViewModel() {

    //region var
    var authResponse by mutableStateOf(AuthResponse())
    //endregion

    init {
        getSessionData()
    }

    //region fun
    fun getSessionData() = viewModelScope.launch {
        authUseCase.getSessionData().collect { data ->
            if (!data.token.isNullOrBlank()){
                authResponse = data
            }
        }
    }
    //endregion
}