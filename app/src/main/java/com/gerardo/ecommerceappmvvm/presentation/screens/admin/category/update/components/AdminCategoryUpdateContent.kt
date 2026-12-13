package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultButton
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTextField
import com.gerardo.ecommerceappmvvm.presentation.components.nextFocusActions
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.AdminCategoryUpdateState
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

@Composable
fun AdminCategoryUpdateContent(paddingValues: PaddingValues, state: AdminCategoryUpdateState, actions: AdminCategoryUpdateContentActions) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier =
        Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(Dimens.spacingXXl))

        val imageModifier =
            Modifier
                .padding(top = Dimens.spacingXXl)
                .size(150.dp)
                .clip(CircleShape)
                .align(Alignment.CenterHorizontally)
                .clickable { actions.onOpenDialog() }

        if (state.image.isNotEmpty()) {
            AsyncImage(
                model = state.image,
                contentDescription = "Add Category",
                modifier = imageModifier
            )
        } else {
            Image(
                modifier = imageModifier,
                painter = painterResource(id = R.drawable.image_add),
                contentDescription = "Add Category"
            )
        }

        Spacer(modifier = Modifier.height(Dimens.spacingXXl))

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
                containerColor = Color.White
            )
        ) {
            Column(
                modifier =
                Modifier
                    .padding(Dimens.spacingLg)
                    .weight(1f)
                    .imePadding()
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = stringResource(R.string.str_category),
                    modifier = Modifier.padding(bottom = Dimens.spacingLg),
                    fontWeight = FontWeight.Bold,
                    fontSize = Dimens.textXl,
                    color = Color.Black
                )
                DefaultTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.name,
                    onValueChange = { actions.onNameInput(it) },
                    label = stringResource(id = R.string.str_category_name),
                    icon = Icons.Default.List,
                    imeAction = ImeAction.Next,
                    keyboardActions = nextFocusActions(focusManager)
                )
                DefaultTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.description,
                    onValueChange = { actions.onDescriptionInput(it) },
                    label = stringResource(id = R.string.str_description),
                    icon = Icons.Default.Info,
                    imeAction = ImeAction.Done,
                    keyboardActions = nextFocusActions(focusManager)
                )

                Spacer(modifier = Modifier.weight(1f))
                DefaultButton(
                    modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    text = stringResource(id = R.string.str_create_category),
                    onClick = { actions.onUpdateClick() },
                    isEnable = state.isFormValid
                )
            }
        }
    }
}

//region preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminCategoryUpdateContentPreview() {
    KotlinEcommerceMVVMTheme {
        AdminCategoryUpdateContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state = AdminCategoryUpdateState(),
            actions =
            AdminCategoryUpdateContentActions(
                onUpdateClick = {},
                onNameInput = {},
                onDescriptionInput = {},
                onOpenDialog = {}
            )
        )
    }
}

//endregion
