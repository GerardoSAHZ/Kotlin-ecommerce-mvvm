package com.gerardo.ecommerceappmvvm.presentation.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens

@Composable
fun DefaultButton(
    onClick: () -> Unit,
    modifier: Modifier,
    text: String,
    color: Color = MaterialTheme.colorScheme.primary,
    icon: ImageVector = Icons.Default.ArrowForward,
    isEnable: Boolean = true
) {
    Button(
        // llama a la lambda recibida
        onClick = { onClick() },
        // onClick = onClick,  este es el quivalente pero para cuando solo es una linea y no se tiene que hacer validacion o algo extra
        modifier = modifier,
        enabled = isEnable,
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = ""
        )
        Spacer(modifier = Modifier.width(Dimens.spacingSm))
        Text(
            maxLines = 1,
            text = text
        )
    }
}
