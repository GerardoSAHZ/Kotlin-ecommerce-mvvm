package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel  //habilita la inyeccion en el vm “Hilt, este es un ViewModel, tú debes crearlo y gestionarlo.”
class LoginViewModel @Inject constructor(): ViewModel() {    //@Inject constructor() “Hilt, así es como se construye esta clase.”

    var email by  mutableStateOf("")
    var password by  mutableStateOf("")
}