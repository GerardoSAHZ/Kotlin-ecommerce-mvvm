package com.gerardo.ecommerceappmvvm.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginScreen
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinEcommerceMVVMTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    LoginScreen()
                }
            }
        }
    }
}