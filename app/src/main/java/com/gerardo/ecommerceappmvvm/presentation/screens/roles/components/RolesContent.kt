package com.gerardo.ecommerceappmvvm.presentation.screens.roles.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesTestTags
import com.gerardo.ecommerceappmvvm.presentation.screens.roles.RolesUiState
import com.gerardo.ecommerceappmvvm.ui.theme.Dimens
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

@Composable
fun RolesContent(paddingValues: PaddingValues, state: RolesUiState, onRoleClick: (Rol) -> Unit) {
    Box(
        modifier =
        Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize()
    ) {
        when {
            state.isLoading ->
                ProgressBar(
                    modifier = Modifier.testTag(RolesTestTags.LOADING)
                )

            state.roles.isEmpty() ->
                Column(
                    modifier =
                    Modifier
                        .fillMaxSize()
                        .testTag(RolesTestTags.EMPTY),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = stringResource(R.string.str_no_roles))
                }

            else ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    itemsIndexed(
                        items = state.roles,
                        key = { index, rol -> rol.id.ifBlank { "role_$index" } }
                    ) { _, rol ->
                        RolesItem(rol = rol, onClick = { onRoleClick(rol) })
                    }
                }
        }
    }
}

//region Preview
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RolesContentPreview() {
    KotlinEcommerceMVVMTheme {
        RolesContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state =
            RolesUiState(
                roles = listOf(Rol(name = "CLIENT", route = "client_graph")),
                isLoading = false
            ),
            onRoleClick = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RolesContentLoadingPreview() {
    KotlinEcommerceMVVMTheme {
        RolesContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state = RolesUiState(isLoading = true),
            onRoleClick = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RolesContentEmptyPreview() {
    KotlinEcommerceMVVMTheme {
        RolesContent(
            paddingValues = PaddingValues(Dimens.spacingMd),
            state = RolesUiState(roles = emptyList(), isLoading = false),
            onRoleClick = {}
        )
    }
}
//endregion
