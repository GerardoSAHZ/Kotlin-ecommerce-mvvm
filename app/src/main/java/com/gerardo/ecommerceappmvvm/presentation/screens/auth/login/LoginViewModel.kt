package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.presentation.util.handle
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

private const val MIN_PASSWORD_LENGTH = 6

@HiltViewModel // habilita la inyeccion en el vm â€œHilt, este es un ViewModel, tÃº debes crearlo y gestionarlo.â€
class LoginViewModel
@Inject
constructor(
    private val authUseCase: AuthUseCase
) : ViewModel() { // @Inject constructor() â€œHilt, asÃ­ es como se construye esta clase y como resolver sus dependencias.â€

    //region var
    // --- StateFlow para el estado visual de la UI ---
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    // --- SharedFlow para eventos Ãºnicos (navegaciÃ³n, efectos secundarios) ---
    private val _eventFlow =
        MutableSharedFlow<LoginEvent>(
            // No se puede volver a reproducir el evento
            replay = 0,
            // Buffer de eventos de un solo elemento
            extraBufferCapacity = 1,
            // Si hay mÃ¡s eventos, se descarta el mÃ¡s antiguo y se agrega el nuevo
            onBufferOverflow = BufferOverflow.DROP_OLDEST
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
                // Log.d("LoginViewModel", "SessionData: ${data.toJson()}")
                handleLoginSuccess(sessionData, persistSession = false)
            }
        } catch (_: Exception) {
            // Si falla la lectura de sesiÃ³n local, se permite continuar con login manual.
        }
    }

    fun login() {
        if (_uiState.value.isLoading) return

        if (!validateForm()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                val currentState = _uiState.value
                val result = authUseCase.login(currentState.email, currentState.password) // Recibimos el resultado

                result.handle(
                    blankMessageRes = R.string.str_error_response,
                    onSuccess = { data -> handleLoginSuccess(data) },
                    onFailure = { message -> _eventFlow.emit(LoginEvent.ShowError(message)) },
                    onErrorRes = { resId -> _eventFlow.emit(LoginEvent.ShowErrorRes(resId)) }
                )
            } catch (_: Exception) {
                _eventFlow.emit(LoginEvent.ShowErrorRes(R.string.str_unknown_error))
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
            it.copy(password = password, passwordErrorResId = null) // Limpiamos el error al escribir
        }
    }
    //endregion

    private fun validateForm(): Boolean {
        val state = _uiState.value
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(state.email).matches()
        val isPasswordValid = state.password.length >= MIN_PASSWORD_LENGTH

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
        // Guardamos la sesiÃ³n localmente antes de navegar
        if (persistSession) {
            saveSession(data)
        }
        // Evaluamos la regla de negocio de los roles
        val rolesCount = data.user?.roles?.size ?: 0
        val targetEvent = if (rolesCount > 1) LoginEvent.NavigateToRolesSelection else LoginEvent.NavigateToSingleRole
        _eventFlow.emit(targetEvent)
    }
}
