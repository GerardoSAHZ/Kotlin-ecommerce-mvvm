package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginEvent.*
import dagger.hilt.android.lifecycle.HiltViewModel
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
import javax.inject.Inject

@HiltViewModel  //habilita la inyeccion en el vm “Hilt, este es un ViewModel, tú debes crearlo y gestionarlo.”
class LoginViewModel @Inject constructor(
    private val authUseCase: AuthUseCase
): ViewModel() {    //@Inject constructor() “Hilt, así es como se construye esta clase y como resolver sus dependencias.”

    //region var
    // --- StateFlow para el estado visual de la UI ---
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    // --- SharedFlow para eventos únicos (navegación, efectos secundarios) ---
    private val _eventFlow = MutableSharedFlow<LoginEvent>(
        replay = 0, // No se puede volver a reproducir el evento
        extraBufferCapacity = 1, // Buffer de eventos de un solo elemento
        onBufferOverflow = BufferOverflow.DROP_OLDEST // Si hay más eventos, se descarta el más antiguo y se agrega el nuevo
    )
    val eventFlow: SharedFlow<LoginEvent> = _eventFlow.asSharedFlow()
    //endregion

    init {
        getSessionData()
    }
    //region fun

    private suspend fun saveSession(authResponse: AuthResponse) {
        authUseCase.saveSession(authResponse)
    }

    private fun getSessionData() = viewModelScope.launch {
        try {
            val sessionData = authUseCase.getSessionData().firstOrNull()
            if (sessionData != null && !sessionData.accessToken.isNullOrBlank()) {
                //Log.d("LoginViewModel", "SessionData: ${data.toJson()}")
                handleLoginSuccess(sessionData, persistSession = false)
            }
        } catch (_: Exception) {
            // Si falla la lectura de sesión local, se permite continuar con login manual.
        }
    }

    fun login() {

        if (_uiState.value.isLoading) return

        if (!validateForm()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                val currentState = _uiState.value
                val result = authUseCase.login(currentState.email, currentState.password) //Recibimos el resultado

                when (result) {
                    is Resource.Success -> handleLoginSuccess(result.data)
                    is Resource.Failure -> {
                        val message = result.message
                        if (message.isBlank()) {
                            _eventFlow.emit(ShowErrorRes(R.string.str_error_response))
                        } else {
                            _eventFlow.emit(ShowError(message))
                        }
                    }
                    Resource.Loading -> {}
                }
            } catch (_: Exception) {
                _eventFlow.emit(ShowErrorRes(R.string.str_unknown_error))
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
    //region Inputs
    fun onEmailInput(email: String) {
        _uiState.update {
            it.copy(email = email, emailErrorResId = null) // Limpiamos el error al escribir
        }
    }

    fun onPasswordInput(password: String) {
        _uiState.update {
            it.copy(password = password,passwordErrorResId = null ) // Limpiamos el error al escribir
        }
    }
    //endregion


    private fun validateForm(): Boolean {
        val state = _uiState.value
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(state.email).matches()
        val isPasswordValid = state.password.length >= 6

        _uiState.update { currentState ->
            currentState.copy(
                emailErrorResId = if (isEmailValid) null else R.string.str_email_error,
                passwordErrorResId = if (isPasswordValid) null else R.string.str_password_error
            )
        }
        return isEmailValid && isPasswordValid
    }
    //endregion

    private suspend fun handleLoginSuccess(data: AuthResponse, persistSession: Boolean = true) {
        // Guardamos la sesión localmente antes de navegar
        if (persistSession) {
            saveSession(data)
        }
        // Evaluamos la regla de negocio de los roles
        val rolesCount = data.user?.roles?.size ?: 0
        val targetEvent = if (rolesCount > 1) NavigateToRolesSelection else NavigateToSingleRole
        _eventFlow.emit(targetEvent)
    }
}