package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val authUseCase: AuthUseCase) : ViewModel() {

    //region var
    var state by mutableStateOf(RegisterState())
        private set

    var registerResponse by mutableStateOf<Resource<AuthResponse>?>(null)
        private set
    var errorMessage by mutableStateOf("")
        //private set
    //endregion

    //region fun

    fun saveSession(authResponse: AuthResponse) = viewModelScope.launch {
        authUseCase.saveSession(authResponse)
    }

    fun register() = viewModelScope.launch {

        if (isvalidateForm()){
            val user = User(
                name = state.name,
                lastname = state.lastname,
                phone = state.phone,
                email = state.email,
                password = state.password
            )

            registerResponse = Resource.Loading
            val result = authUseCase.register(user)
            registerResponse = result
        }
    }
    fun onNameInput(input: String) {
        state = state.copy(name = input)
    }

    fun onLastnameInput(input: String) {
        state = state.copy(lastname = input)
    }

    fun onEmailInput(input: String) {
        state = state.copy(email = input)
    }

    fun onPhoneInput(input: String) {
        state = state.copy(phone = input)
    }

    fun onPasswordInput(input: String) {
        state = state.copy(password = input)
    }

    fun onConfirmpasswordInput(input: String) {
        state = state.copy(confirmPassword = input)
    }

    fun isvalidateForm(): Boolean {
        if (state.name == ""){
            errorMessage = "Ingresa el nombre"
            return false
        }
        else if (state.lastname == ""){
            errorMessage = "Ingresa el apellido"
            return false
        }
        else if (state.email == ""){
            errorMessage = "Ingresa el email"
            return false
        }
        else if (state.phone == ""){
            errorMessage = "Ingresa el telefono"
            return false
        }
        else if (state.password == ""){
            errorMessage = "Ingresa el password"
            return false
        }
        else if (state.confirmPassword == ""){
            errorMessage = "Ingresa el password de confirmacion"
            return false
        }
        else if (!Patterns.EMAIL_ADDRESS.matcher(state.email).matches()){
            errorMessage = "El email no es valido"
            return false
        }
        else if (state.password.length < 6){
            errorMessage = "La contraseña debe tener al menos 6 caracteres"
            return false
        }
        else if (state.password != state.confirmPassword){
            errorMessage = "Las contraseñas no coinciden"
            return false
        }
        return true
    }

    //endregion
}