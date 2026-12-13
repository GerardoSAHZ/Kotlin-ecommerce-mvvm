package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginUiState
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

private const val BACKGROUND_IMAGE_SCALE = 0.5f

// vm: LoginViewModel = hiltViewModel(), solicita un vm y hilt es el encargado de intancialo
@Composable
fun LoginContent(
    paddingValues: PaddingValues,
    // Recibe el estado puro
    state: LoginUiState,
    actions: LoginContentActions
) {
    val focusManager = LocalFocusManager.current

    Box(
        modifier =
        Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.banner),
            contentDescription = "Imagen de fondo",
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
            modifier =
            Modifier
                .fillMaxWidth()
                .padding(top = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.shopping_cart),
                contentDescription = "Logo",
                modifier =
                Modifier
                    .height(100.dp)
                    .width(100.dp)
            )
            Text(
                text = stringResource(id = R.string.app_name),
                modifier = Modifier.padding(top = Dimens.spacingSm),
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1f))
            Card(
                modifier =
                Modifier
                    // .height(330.dp) si  no usamos height, se adapta al contenido
                    .fillMaxWidth(),
                shape =
                RoundedCornerShape(
                    topEnd = Dimens.spacingXXl,
                    topStart = Dimens.spacingXXl
                ),
                colors =
                CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                )
            ) {
                Column(
                    modifier =
                    Modifier
                        .systemBarsPadding()
                        .imePadding()
                        .padding(Dimens.spacingXl)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = stringResource(R.string.str_login),
                        modifier = Modifier.padding(bottom = Dimens.spacingLg),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.background
                    )
                    DefaultTextField(
                        value = state.email,
                        onValueChange = actions.onEmailChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_email),
                        icon = Icons.Default.Email,
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager),
                        errorText = state.emailErrorResId?.let { stringResource(id = it) }
                    )
                    DefaultTextField(
                        value = state.password,
                        onValueChange = actions.onPasswordChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_password),
                        icon = Icons.Default.Lock,
                        keyboardType = KeyboardType.Password,
                        hideText = true,
                        imeAction = ImeAction.Done,
                        keyboardActions = doneFocusActions(focusManager) { actions.onLoginClick() },
                        errorText = state.passwordErrorResId?.let { stringResource(id = it) }
                    )
                    Spacer(modifier = Modifier.height(Dimens.spacingMd))

                    if (state.isLoading) {
                        ProgressBar(
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    } else {
                        DefaultButton(
                            // Si no usas { }, el código se ejecuta al instante; debe ser un bloque
                            onClick = actions.onLoginClick,
                            modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(Dimens.buttonHeight),
                            text = stringResource(R.string.str_login),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    Spacer(modifier = Modifier.height(Dimens.spacingMd))
                    Row(
                        modifier =
                        Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(text = stringResource(R.string.str_without_account))
                        Spacer(modifier = Modifier.width(Dimens.spacingSm))
                        Text(
                            text = stringResource(R.string.str_register),
                            modifier = Modifier.clickable { actions.onNavigateToRegister() },
                            color = MaterialTheme.colorScheme.secondary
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
fun LoginContentPreview() {
    KotlinEcommerceMVVMTheme {
        LoginContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state =
            LoginUiState(
                emailErrorResId = R.string.str_email_error
            ),
            actions =
            LoginContentActions(
                onEmailChange = {},
                onPasswordChange = {},
                onLoginClick = {},
                onNavigateToRegister = {}
            )
        )
    }
}
//endregion
