package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import android.content.Context
import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel  //habilita la inyeccion en el vm “Hilt, este es un ViewModel, tú debes crearlo y gestionarlo.”
class LoginViewModel @Inject constructor(private val authUseCase: AuthUseCase, @ApplicationContext private val context: Context): ViewModel() {    //@Inject constructor() “Hilt, así es como se construye esta clase y como resolver sus dependencias.”

    //region var
    var state by mutableStateOf(LoginState())  //encapsular y exponer de forma segura el estado de la UI, haciendo que Compose se recomonga automáticamente
        private set

    var errorMessage by mutableStateOf("")
        //private set

    //login response
    var loginResponse by mutableStateOf<Resource<AuthResponse>?>(null) // by nos ahorra usar .value
        private set
    //endregion

    init {
        getSessionData()
    }
    //region fun

    fun saveSession(authResponse: AuthResponse) = viewModelScope.launch {
            authUseCase.saveSession(authResponse)
    }

    fun getSessionData() = viewModelScope.launch {
        authUseCase.getSessionData().collect { data ->
            if (!data.accessToken.isNullOrBlank()){
                //Log.d("LoginViewModel", "SessionData: ${data.toJson()}")
                loginResponse = Resource.Success(data)
            }
        }
    }

    fun login() = viewModelScope.launch {
        if (isValidateForm()){
            loginResponse = Resource.Loading
            val result = authUseCase.login(state.email, state.password) //Recibimos el resultado
            if (result is Resource.Success){
                saveSession(result.data)
            }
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
            errorMessage = context.getString(R.string.str_email_error)
            return false
        }

        else if (state.password.length < 6) {
                errorMessage = context.getString(R.string.str_password_error)
                return false
        }
        return true
    }

    //endregion
}