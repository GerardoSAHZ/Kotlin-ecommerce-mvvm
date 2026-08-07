package com.gerardo.ecommerceappmvvm.presentation.components

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation


@Composable
fun DefaultTextField(
    value: String,
    onValueChange: (value: String) -> Unit,
    modifier: Modifier,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    hideText: Boolean = false,
    imeAction: ImeAction = ImeAction.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
){

    OutlinedTextField(
        value = value,
        onValueChange = { text ->
            onValueChange(text)
        },
        modifier = modifier,
        label = {
            Text(text = label)
        },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = "",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        keyboardActions = keyboardActions,
        visualTransformation = if(hideText) PasswordVisualTransformation() else VisualTransformation.None,
        singleLine = true
    )
}

@Composable
fun nextFocusActions(focusManager: FocusManager): KeyboardActions {
    return KeyboardActions (
        onNext = {focusManager.moveFocus(FocusDirection.Down)}
    )
}

@Composable
fun doneFocusActions(focusManager: FocusManager, onDoneAction: () -> Unit = {}): KeyboardActions {
    return  KeyboardActions(
        onDone = { focusManager.clearFocus()
        onDoneAction()
        }
    )
}
