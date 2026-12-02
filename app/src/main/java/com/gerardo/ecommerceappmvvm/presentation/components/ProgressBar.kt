package com.gerardo.ecommerceappmvvm.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ProgressBar(
    color: Color = MaterialTheme.colorScheme.primary,       // Color de la barra giratoria
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant, // Color del riel/fondo
    strokeWidth: Dp = 4.dp,
    modifier: Modifier = Modifier
){

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = color,
            trackColor = trackColor,
            strokeWidth = strokeWidth
        )
    }
}