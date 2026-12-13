package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.mapper.toUser
import com.gerardo.ecommerceappmvvm.presentation.util.handle
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val MIN_PASSWORD_LENGTH = 6

@HiltViewModel
class RegisterViewModel
@Inject
constructor(private val authUseCase: AuthUseCase) : ViewModel() {
    //region var
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState = _uiState.asStateFlow()

    private val _eventFlow =
        MutableSharedFlow<RegisterEvent>(
            replay = 0,
            extraBufferCapacity = 1,
            onBufferOverflow = BufferOverflow.DROP_OLDEST
        )
    val eventFlow: SharedFlow<RegisterEvent> = _eventFlow.asSharedFlow()
    //endregion

    //region fun

    private suspend fun saveSession(authResponse: AuthResponse) {
        authUseCase.saveSession(authResponse)
    }

    fun register() {
        if (_uiState.value.isLoading) return
        if (!validateForm()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val result = authUseCase.register(_uiState.value.toUser())

                result.handle(
                    blankMessageRes = R.string.str_error_response,
                    onSuccess = { data -> handleRegisterSuccess(data) },
                    onFailure = { message -> _eventFlow.emit(RegisterEvent.ShowError(message)) },
                    onErrorRes = { resId -> _eventFlow.emit(RegisterEvent.ShowErrorRes(resId)) }
                )
            } catch (_: Exception) {
                _eventFlow.emit(RegisterEvent.ShowErrorRes(R.string.str_unknown_error))
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    //region inputs
    fun onNameInput(input: String) {
        _uiState.update { it.copy(name = input, nameErrorResId = null) }
    }

    fun onLastnameInput(input: String) {
        _uiState.update { it.copy(lastname = input, lastnameErrorResId = null) }
    }

    fun onEmailInput(input: String) {
        _uiState.update { it.copy(email = input, emailErrorResId = null) }
    }

    fun onPhoneInput(input: String) {
        _uiState.update { it.copy(phone = input, phoneErrorResId = null) }
    }

    fun onPasswordInput(input: String) {
        _uiState.update { it.copy(password = input, passwordErrorResId = null) }
    }

    fun onConfirmPasswordInput(input: String) {
        _uiState.update { it.copy(confirmPassword = input, confirmPasswordErrorResId = null) }
    }

    //endregion
    private fun validateForm(): Boolean {
        val state = _uiState.value
        val nameError = if (state.name.isNotBlank()) null else R.string.str_name_required
        val lastnameError = if (state.lastname.isNotBlank()) null else R.string.str_lastname_required
        val phoneError = if (state.phone.isNotBlank()) null else R.string.str_phone_error
        val credentialsErrors = validateCredentials(state)

        _uiState.update {
            it.copy(
                nameErrorResId = nameError,
                lastnameErrorResId = lastnameError,
                emailErrorResId = credentialsErrors.email,
                phoneErrorResId = phoneError,
                passwordErrorResId = credentialsErrors.password,
                confirmPasswordErrorResId = credentialsErrors.confirmPassword
            )
        }

        return listOf(
            nameError,
            lastnameError,
            credentialsErrors.email,
            phoneError,
            credentialsErrors.password,
            credentialsErrors.confirmPassword
        ).all { it == null }
    }

    //endregion

    private suspend fun handleRegisterSuccess(data: AuthResponse) {
        try {
            saveSession(data)
        } catch (_: Exception) {
            // El registro en servidor fue exitoso; si falla el guardado local, continuamos con la navegación.
        }
        _eventFlow.emit(RegisterEvent.RegisterSuccess)
    }
}

private fun validateCredentials(state: RegisterUiState): CredentialsErrors = CredentialsErrors(
    email =
    when {
        state.email.isBlank() -> R.string.str_email_required
        !Patterns.EMAIL_ADDRESS.matcher(state.email).matches() -> R.string.str_email_error
        else -> null
    },
    password = if (state.password.length >= MIN_PASSWORD_LENGTH) null else R.string.str_password_error,
    confirmPassword =
    when {
        state.confirmPassword.isBlank() -> R.string.str_confirm_password_error
        state.password != state.confirmPassword -> R.string.str_password_match_error
        else -> null
    }
)

private data class CredentialsErrors(
    val email: Int?,
    val password: Int?,
    val confirmPassword: Int?
)
