package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast

@Composable
fun Login(
    loginResponse: Resource<AuthResponse>?,
    onNavigateToRolesSelection: () -> Unit,
    onNavigateToSingleRole: () -> Unit,
) {

    when (loginResponse) {

        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            val user = loginResponse.data.user
            val rolesCount = user?.roles?.size ?: 0 // Manejo seguro de nulos sin !!
            LaunchedEffect(loginResponse) {
                if (rolesCount > 1){ //tiene mas de un rol
                    onNavigateToRolesSelection()
                }else{ //tiene solo un rol
                    onNavigateToSingleRole()
                }
            }
        }

        is Resource.Failure -> {
            ShowToast(loginResponse.message)
        }
        else -> {
            if(loginResponse != null)  ShowToast(R.string.str_error_response )
        }
    }
}

