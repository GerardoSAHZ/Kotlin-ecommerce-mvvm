package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import coil.compose.AsyncImage
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultButton
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTextField
import com.gerardo.ecommerceappmvvm.presentation.components.doneFocusActions
import com.gerardo.ecommerceappmvvm.presentation.components.nextFocusActions
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.ProfileUpdateState
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

private const val BACKGROUND_IMAGE_SCALE = 0.6f

@Composable
fun ProfileUpdateContent(paddingValues: PaddingValues, state: ProfileUpdateState, actions: ProfileUpdateContentActions) {
    val focusManager = LocalFocusManager.current

    Box(
        modifier =
        Modifier
            .fillMaxSize()
    ) {
        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(id = R.drawable.profile_background),
            contentDescription = "Profile Background",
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
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
        ) {
            Spacer(modifier = Modifier.height(Dimens.spacingXXl))

            val imageModifier =
                Modifier
                    .padding(top = Dimens.spacingXXl)
                    .size(150.dp)
                    .clip(CircleShape)
                    .align(Alignment.CenterHorizontally)
                    .clickable { actions.onOpenDialog() }

            if (!state.image.isNullOrEmpty()) {
                AsyncImage(
                    model = state.image,
                    contentDescription = "Profile Image",
                    modifier = imageModifier,
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    modifier = imageModifier,
                    painter = painterResource(id = R.drawable.user_image),
                    contentDescription = "Profile"
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Card(
                modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = Dimens.spacingMd),
                shape =
                RoundedCornerShape(
                    topEnd = Dimens.cornerXl,
                    topStart = Dimens.cornerXl
                ),
                colors =
                CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.7f)
                )
            ) {
                Column(
                    modifier =
                    Modifier
                        .padding(Dimens.spacingLg)
                        // .systemBarsPadding()
                        .imePadding()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = stringResource(R.string.str_update),
                        modifier = Modifier.padding(bottom = Dimens.spacingLg),
                        fontWeight = FontWeight.Bold,
                        fontSize = Dimens.textXl,
                        color = Color.Black
                    )
                    DefaultTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.name,
                        onValueChange = { actions.onNameInput(it) },
                        label = stringResource(id = R.string.str_names),
                        icon = Icons.Outlined.Person,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager)
                    )
                    DefaultTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.lastname,
                        onValueChange = { actions.onLastnameInput(it) },
                        label = stringResource(id = R.string.str_last_names),
                        icon = Icons.Default.Person,
                        imeAction = ImeAction.Next,
                        keyboardActions = nextFocusActions(focusManager)
                    )
                    DefaultTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.phone,
                        onValueChange = { actions.onPhoneInput(it) },
                        label = stringResource(id = R.string.str_phone),
                        icon = Icons.Default.Phone,
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Done,
                        keyboardActions = doneFocusActions(focusManager)
                    )

                    Spacer(modifier = Modifier.height(Dimens.spacingXXl))
                    DefaultButton(
                        modifier = Modifier.fillMaxWidth(),
                        text = stringResource(id = R.string.str_confirm),
                        onClick = { actions.onUpdateClick() }
                    )
                }
            }
        }
    }
}

//region Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileContentPreview() {
    KotlinEcommerceMVVMTheme {
        ProfileUpdateContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state = ProfileUpdateState(),
            actions =
            ProfileUpdateContentActions(
                onNameInput = {},
                onLastnameInput = {},
                onPhoneInput = {},
                onOpenDialog = {},
                onUpdateClick = {}
            )
        )
    }
}
//endregion
