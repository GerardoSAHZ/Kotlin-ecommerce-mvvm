package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.presentation.navigation.toAppGraphOrNull
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class RolesViewModel
@Inject
constructor(private val authUseCase: AuthUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(RolesUiState())
    val uiState: StateFlow<RolesUiState> = _uiState.asStateFlow()

    private val _eventFlow =
        MutableSharedFlow<RolesEvent>(
            replay = 0,
            extraBufferCapacity = 1,
            onBufferOverflow = BufferOverflow.DROP_OLDEST
        )
    val eventFlow: SharedFlow<RolesEvent> = _eventFlow.asSharedFlow()

    private var navigationPending = false

    init {
        getSessionData()
    }

    @Suppress("TooGenericExceptionCaught")
    private fun getSessionData() = viewModelScope.launch {
        val sessionData =
            try {
                authUseCase.getSessionData().firstOrNull()
            } catch (e: Exception) {
                Log.e(TAG, "No se pudo leer la sesion local", e)
                null
            }

        if (sessionData == null || sessionData.accessToken.isNullOrBlank()) {
            // Sin sesión no hay pantalla de roles posible: se mantiene el loading mientras
            // el Screen ejecuta la navegación de vuelta al flujo de autenticación.
            _eventFlow.emit(RolesEvent.SessionUnavailable)
            return@launch
        }

        _uiState.update {
            it.copy(
                roles = sessionData.user?.roles.orEmpty(),
                isLoading = false
            )
        }
    }

    fun onRoleClick(role: Rol) {
        if (navigationPending) return

        val destination = role.toAppGraphOrNull()
        if (destination == null) {
            viewModelScope.launch {
                _eventFlow.emit(RolesEvent.ShowErrorRes(R.string.str_unknown_role))
            }
            return
        }

        navigationPending = true
        viewModelScope.launch {
            _eventFlow.emit(RolesEvent.NavigateToRole(destination))
        }
    }

    private companion object {
        const val TAG = "RolesViewModel"
    }
}
