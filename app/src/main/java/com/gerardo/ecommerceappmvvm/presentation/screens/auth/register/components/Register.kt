package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast

@Composable
fun Register(
    response: Resource<AuthResponse>?,
    onRegisterSuccess: () -> Unit
) {

    when(response){
        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            LaunchedEffect(Unit) {
                onRegisterSuccess()
            }
        }

        is Resource.Failure -> {
            ShowToast(response.message)
        }
        else -> {
            if(response != null)  ShowToast(R.string.str_error_response )
        }
    }
}