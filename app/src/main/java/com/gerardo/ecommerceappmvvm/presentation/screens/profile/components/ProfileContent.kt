package com.gerardo.ecommerceappmvvm.presentation.screens.profile.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultButton

@Composable
fun ProfileContent(
    paddingValues: PaddingValues,
    onLogoutClick: () -> Unit,
    ) {

    DefaultButton(
        modifier = Modifier.padding(paddingValues = paddingValues),
        text = "Logout",
        onClick = {onLogoutClick()}
    )
}