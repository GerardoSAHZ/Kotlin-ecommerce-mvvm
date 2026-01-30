package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.components

import android.widget.Toast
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.Dimens
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultButton
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTextField
import com.gerardo.ecommerceappmvvm.ui.theme.Blue700
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.presentation.navigation.screen.AuthScreen
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.gerardo.ecommerceappmvvm.presentation.screens.auth.login.LoginViewModel

//vm: LoginViewModel = hiltViewModel(), solicita un vm y hilt es el encargado de intancialo
@Composable
fun LoginContent(navController: NavHostController, paddingValues: PaddingValues, vm: LoginViewModel = hiltViewModel()){

    val state = vm.state
    val context = LocalContext.current

    LaunchedEffect(key1 = vm.errorMessage) {
        if (vm.errorMessage != ""){
            Toast.makeText(context, vm.errorMessage, Toast.LENGTH_LONG).show()
        }
    }
    Box(
        modifier = Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.banner),
            contentDescription = "Imagen de fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            colorFilter = ColorFilter.colorMatrix(
                ColorMatrix().apply {
                    setToScale(0.5f, 0.5f, 0.5f, 1f)
                }
            )
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.shopping_cart),
                contentDescription = "Logo",
                modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
            )
            Text(
                text = stringResource(id = R.string.app_name),
                modifier = Modifier.padding(top = 8.dp),
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1f))
            Card(
                modifier = Modifier
                    //.height(330.dp) si  no usamos height, se adapta al contenido
                    .fillMaxWidth(),
                shape = RoundedCornerShape(
                    topEnd = Dimens.spacingXXl,
                    topStart = Dimens.spacingXXl
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.7f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .padding(Dimens.spacingXl)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = stringResource(R.string.str_login),
                        modifier = Modifier.padding(bottom = Dimens.spacingLg),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.Black
                    )
                    DefaultTextField(
                        value = state.email,
                        onValueChange = { text ->
                            vm.onEmailInput(text)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_email),
                        icon = Icons.Default.Email,
                        keyboardType = KeyboardType.Email
                    )
                    DefaultTextField(
                        value = state.password,
                        onValueChange = { text ->
                            vm.onPasswordInput(text)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.str_password),
                        icon = Icons.Default.Lock,
                        keyboardType = KeyboardType.Password,
                        hideText = true
                    )
                    Spacer(modifier = Modifier.height(Dimens.spacingMd))
                    DefaultButton(
                        onClick = { vm.validateForm() }, //Si no usas { }, el código se ejecutaría en ese mismo instante, lo cual sería incorrecto. y tambien porque es un bloque de codigo a ejecutar
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(Dimens.buttonHeight),
                        text = stringResource(R.string.str_login),
                        color = Blue700
                    )
                    Spacer(modifier = Modifier.height(Dimens.spacingMd))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(text = stringResource(R.string.str_without_account))
                        Spacer(modifier = Modifier.width(Dimens.spacingSm))
                        Text(
                            text = stringResource(R.string.str_register),
                            modifier = Modifier.clickable { navController.navigate(route = AuthScreen.Register.route)},
                            color = Blue700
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
    val navController = rememberNavController()
    KotlinEcommerceMVVMTheme {
        LoginContent(
            navController = navController,
            paddingValues = PaddingValues(16.dp)
        )
    }
}
//endregion