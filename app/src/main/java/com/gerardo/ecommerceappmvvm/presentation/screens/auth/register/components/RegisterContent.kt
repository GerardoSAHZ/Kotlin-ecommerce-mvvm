package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultButton
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTextField
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.doneFocusActions
import com.gerardo.ecommerceappmvvm.presentation.components.nextFocusActions
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.register.RegisterUiState
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

private const val BACKGROUND_IMAGE_SCALE = 0.6f

@Composable
fun RegisterContent(paddingValues: PaddingValues, state: RegisterUiState, actions: RegisterContentActions) {
    val focusManager = LocalFocusManager.current

    Box(
        modifier =
        Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.banner_form),
            contentDescription = "",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            colorFilter =
            ColorFilter.colorMatrix(
                ColorMatrix().apply {
                    setToScale(
                        BACKGROUND_IMAGE_SCALE,
                        BACKGROUND_IMAGE_SCALE,
                        BACKGROUND_IMAGE_SCALE,
                        1f
                    )
                }
            )
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth().padding(top = Dimens.spacingXl),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.user_image),
                    contentDescription = "",
                    modifier =
                    Modifier
                        .height(80.dp)
                        .width(80.dp)
                )
                Text(
                    text = stringResource(R.string.str_enter_inf),
                    modifier = Modifier.padding(top = Dimens.spacingSm, start = Dimens.spacingMd),
                    color = Color.White,
                    fontSize = Dimens.textLg,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape =
                RoundedCornerShape(
                    topStart = Dimens.cornerXl,
                    topEnd = Dimens.cornerXl
                ),
                colors =
                CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.8f)
                )
            ) {
                Column(
                    modifier =
                    Modifier
                        .padding(Dimens.spacingXl)
                        .systemBarsPadding()
                        .imePadding()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = stringResource(R.string.str_register),
                        modifier = Modifier.padding(bottom = Dimens.spacingLg),
                        fontWeight = FontWeight.Bold,
                        fontSize = Dimens.textXl,
                        color = Color.Black
                    )
                    DefaultTextField(
                        value = state.name,
                        onValueChange = actions.onNameInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_names),
                        icon = Icons.Default.Person,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager),
                        errorText = state.nameErrorResId?.let { stringResource(id = it) }
                    )
                    DefaultTextField(
                        value = state.lastname,
                        onValueChange = actions.onLastnameInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_last_names),
                        icon = Icons.Outlined.Person,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager),
                        errorText = state.lastnameErrorResId?.let { stringResource(id = it) }
                    )
                    DefaultTextField(
                        value = state.email,
                        onValueChange = actions.onEmailInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_email),
                        icon = Icons.Default.Email,
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager),
                        errorText = state.emailErrorResId?.let { stringResource(id = it) }
                    )
                    DefaultTextField(
                        value = state.phone,
                        onValueChange = actions.onPhoneInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_phone),
                        icon = Icons.Default.Phone,
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager),
                        errorText = state.phoneErrorResId?.let { stringResource(id = it) }
                    )
                    DefaultTextField(
                        value = state.password,
                        onValueChange = actions.onPasswordInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_password),
                        icon = Icons.Default.Lock,
                        keyboardType = KeyboardType.Password,
                        hideText = true,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager),
                        errorText = state.passwordErrorResId?.let { stringResource(id = it) }
                    )
                    DefaultTextField(
                        value = state.confirmPassword,
                        onValueChange = actions.onConfirmPasswordInput,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_confirm_password),
                        icon = Icons.Outlined.Lock,
                        keyboardType = KeyboardType.Password,
                        hideText = true,
                        imeAction = ImeAction.Done,
                        keyboardActions = doneFocusActions(focusManager) { actions.onRegisterClick() },
                        errorText = state.confirmPasswordErrorResId?.let { stringResource(id = it) }
                    )
                    Spacer(modifier = Modifier.height(Dimens.spacingMd))

                    if (state.isLoading) {
                        ProgressBar()
                    } else {
                        DefaultButton(
                            onClick = actions.onRegisterClick,
                            modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(Dimens.buttonHeight),
                            text = stringResource(R.string.str_confirm)
                        )
                    }
                }
            }
        }
    }
}

//region Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterContentPreview() {
    KotlinEcommerceMVVMTheme {
        RegisterContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state = RegisterUiState(),
            actions =
            RegisterContentActions(
                onNameInput = {},
                onLastnameInput = {},
                onEmailInput = {},
                onPhoneInput = {},
                onPasswordInput = {},
                onConfirmPasswordInput = {},
                onRegisterClick = {}
            )
        )
    }
}
//endregion
