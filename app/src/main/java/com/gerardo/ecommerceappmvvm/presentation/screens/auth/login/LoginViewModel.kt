package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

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

@HiltViewModel  //habilita la inyeccion en el vm “Hilt, este es un ViewModel, tú debes crearlo y gestionarlo.”
class LoginViewModel @Inject constructor(): ViewModel() {    //@Inject constructor() “Hilt, así es como se construye esta clase.”

    //region var
    var state by mutableStateOf(LoginState())  //encapsular y exponer de forma segura el estado de la UI, haciendo que Compose se recomonga automáticamente
        private set

    var errorMessage by mutableStateOf("")
        private set

    //endregion

    //region fun
    fun onEmailInput(email: String){
        state = state.copy(email = email)
    }

    fun onPasswordInput(password: String){
        state = state.copy(password = password)
    }


    fun validateForm()  = viewModelScope.launch {
        if (!Patterns.EMAIL_ADDRESS.matcher(state.email).matches()){
            errorMessage = "El email no es valido"
        }
        else if (state.password.length < 6){
            errorMessage = "La contraseña debe tener al menos 6 caracteres"
        }

        delay(3000)
        errorMessage = ""
    }

    //endregion
}