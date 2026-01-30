package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor() : ViewModel() {

    //region var
    var state by mutableStateOf(RegisterState())
        private set
    var errorMessage by mutableStateOf("")
        private set
    //endregion

    //region fun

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

    fun validateForm()  = viewModelScope.launch {
        if (state.name == ""){
            errorMessage = "Ingresa el nombre"
        }
        else if (state.lastname == ""){
            errorMessage = "Ingresa el apellido"
        }
        else if (state.email == ""){
            errorMessage = "Ingresa el email"
        }
        else if (state.phone == ""){
            errorMessage = "Ingresa el telefono"
        }
        else if (state.password == ""){
            errorMessage = "Ingresa el password"
        }
        else if (state.confirmPassword == ""){
            errorMessage = "Ingresa el password de confirmacion"
        }
        else if (!Patterns.EMAIL_ADDRESS.matcher(state.email).matches()){
            errorMessage = "El email no es valido"
        }
        else if (state.password.length < 6){
            errorMessage = "La contraseña debe tener al menos 6 caracteres"
        }
        else if (state.password != state.confirmPassword){
            errorMessage = "Las contraseñas no coinciden"
        }

        delay(3000)
        errorMessage = ""
    }

    //endregion
}