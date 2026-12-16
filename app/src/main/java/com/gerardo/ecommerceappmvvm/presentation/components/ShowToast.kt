package com.gerardo.ecommerceappmvvm.presentation.components

import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
fun ShowToast(@StringRes messageRes: Int) {
    val context = LocalContext.current
    ShowToast(message = context.getString(messageRes))
}

@Composable
fun ShowToast(message: String) {
    val context = LocalContext.current
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}
