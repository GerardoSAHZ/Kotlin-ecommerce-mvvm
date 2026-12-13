package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.components.DialogCapturePicture
import com.gerardo.ecommerceappmvvm.presentation.components.ResourceHandler
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.components.AdminCategoryUpdateContent
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.components.AdminCategoryUpdateContentActions
import com.gerardo.ecommerceappmvvm.ui.theme.Gray200
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme

@Composable
fun AdminCategoryUpdateScreen(onBackClick: () -> Unit, vm: AdminCategoryUpdateViewModel = hiltViewModel()) {
    //region properties
    val stateDialog = remember { mutableStateOf(false) }
    vm.resultingActivityHandler.handle()
    //endregion

    Scaffold(
        topBar = {
            DefaultTopBar(
                title = stringResource(id = R.string.str_update_category),
                upAvailable = true,
                onBackClick = onBackClick
            )
        },
        containerColor = Gray200
    ) { paddingValues ->
        AdminCategoryUpdateContent(
            paddingValues = paddingValues,
            state = vm.state,
            actions =
            AdminCategoryUpdateContentActions(
                onUpdateClick = vm::onUpdateCategory,
                onNameInput = vm::onNameInput,
                onDescriptionInput = vm::onDescriptionInput,
                onOpenDialog = { stateDialog.value = true }
            )
        )

        if (stateDialog.value) {
            DialogCapturePicture(
                showDialog = true,
                onDismiss = { stateDialog.value = false },
                takePhoto = {
                    stateDialog.value = false
                    vm.takePhoto()
                },
                pickImage = {
                    stateDialog.value = false
                    vm.pickImage()
                }
            )
        }
        ResourceHandler(
            vm.categoryResponse,
            onSuccess = {},
            successMessage = R.string.str_update_user
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminCategoryUpdateScreenPreview() {
    KotlinEcommerceMVVMTheme {
        AdminCategoryUpdateScreen(
            onBackClick = {}
        )
    }
}
