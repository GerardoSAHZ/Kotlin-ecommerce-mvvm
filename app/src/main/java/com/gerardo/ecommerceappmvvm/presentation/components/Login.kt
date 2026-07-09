package com.gerardo.ecommerceappmvvm.presentation.components

import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.AuthScreen
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginViewModel

@Composable
fun Login(navController: NavHostController, vm: LoginViewModel = hiltViewModel()) {

    when (val response = vm.loginResponse) {

        Resource.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is Resource.Success -> {
            LaunchedEffect(Unit) {
                navController.navigate(route = AuthScreen.Home.route)
            }
        }

        is Resource.Failure -> {
            showToast(response.message)
        }
        else -> {
            if(response != null)  showToast(R.string.str_error_response )
        }
    }
}

@Composable
fun showToast(@StringRes messageRes: Int) {
    val context = LocalContext.current
    Toast.makeText(context, context.getString(messageRes), Toast.LENGTH_SHORT).show()
}

@Composable
fun showToast(message: String) {
    val context = LocalContext.current
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}