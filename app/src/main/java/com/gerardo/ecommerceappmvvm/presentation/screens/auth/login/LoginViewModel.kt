package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Response
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel  //habilita la inyeccion en el vm “Hilt, este es un ViewModel, tú debes crearlo y gestionarlo.”
class LoginViewModel @Inject constructor(private val authUseCase: AuthUseCase): ViewModel() {    //@Inject constructor() “Hilt, así es como se construye esta clase y como resolver sus dependencias.”

    //region var
    var state by mutableStateOf(LoginState())  //encapsular y exponer de forma segura el estado de la UI, haciendo que Compose se recomonga automáticamente
        private set

    var errorMessage by mutableStateOf<Int?>(null)
        private set

    //login response
    var loginResponse by mutableStateOf<Response<User>?>(null) // by nos ahorra usar .value
        private set
    //endregion

    //region fun

    fun login() = viewModelScope.launch {
        if (isValidateForm()){
            loginResponse = Response.Loading  //Espiendo
            val result = authUseCase.login(state.email, state.password) //Recibimos el resultado
            loginResponse = result //Exitosa / Error
            Log.d("LoginViewModel", "Response: $loginResponse")
        }
    }
    fun onEmailInput(email: String){
        state = state.copy(email = email)
    }

    fun onPasswordInput(password: String){
        state = state.copy(password = password)
    }


    fun isValidateForm(): Boolean {

        if(!Patterns.EMAIL_ADDRESS.matcher(state.email).matches()) {
            errorMessage = R.string.str_email_error
            return false
        }

        else if (state.password.length < 6) {
                errorMessage = R.string.str_password_error
                return false
        }
        return true
    }

    //endregion
}