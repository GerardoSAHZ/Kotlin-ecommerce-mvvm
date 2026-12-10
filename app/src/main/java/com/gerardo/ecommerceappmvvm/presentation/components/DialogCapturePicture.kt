package com.gerardo.ecommerceappmvvm.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

@Composable
fun DialogCapturePicture(showDialog: Boolean, onDismiss: () -> Unit, takePhoto: () -> Unit, pickImage: () -> Unit) {
    if (showDialog) {
        AlertDialog(
            modifier =
            Modifier
                .fillMaxWidth()
                .height(150.dp),
            // si se da click fuera del dialogo se cerrara
            onDismissRequest = onDismiss,
            containerColor = Color.White,
            title = {
                Text(
                    text = stringResource(R.string.str_select_option),
                    fontSize = Dimens.textXl,
                    color = Color.Black
                )
            },
            confirmButton = {
                Button(
                    modifier = Modifier.width(130.dp),
                    onClick = {
                        onDismiss()
                        pickImage()
                    }
                ) {
                    Text(text = stringResource(R.string.str_gallery))
                }
            },
            dismissButton = {
                Button(
                    modifier = Modifier.width(130.dp),
                    onClick = {
                        onDismiss()
                        takePhoto()
                    }
                ) {
                    Text(text = stringResource(R.string.str_camera))
                }
            }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DialogCapturePicturePreview() {
    KotlinEcommerceMVVMTheme {
        DialogCapturePicture(
            showDialog = true,
            onDismiss = { },
            takePhoto = { },
            pickImage = { }
        )
    }
}
