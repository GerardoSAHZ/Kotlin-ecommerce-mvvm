package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.components.DialogCapturePicture
import com.gerardo.ecommerceappmvvm.presentation.components.ResourceHandler
import com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.components.AdminCategoryCreateContent
import com.gerardo.ecommerceappmvvm.ui.theme.Gray200

@Composable
fun AdminCategoryCreateScreen(navController: NavHostController) {

    //region properties
    val vm: AdminCategoryCreateViewModel = hiltViewModel()
    val stateDialog = remember { mutableStateOf(false) }
    vm.resultingActivityHandler.handle()
    //endregion

    Scaffold(
        topBar = {
            DefaultTopBar(
                title = stringResource( id=R.string.str_new_category),
                upAvailable = true,
                navcontroller = navController,
                onBackClick = { navController.popBackStack() }
            )
        },
        containerColor = Gray200
    ) { paddingValues ->
        AdminCategoryCreateContent(
            paddingValues = paddingValues,
            state = vm.state,
            onCreateClick = {vm.createCategory()},
            onNameInput = {vm.onNameInput(it)},
            onDescriptionInput = {vm.onDescriptionInput(it)},
            onOpenDialog = {stateDialog.value = true}

        )

        if (stateDialog.value){
            DialogCapturePicture(
                showDialog = true,
                onDismiss = {stateDialog.value = false },
                takePhoto = {
                    stateDialog.value = false
                    vm.takePhoto()
                },
                pickImage = {
                    stateDialog.value = false
                    vm.pickImage()}
            )
        }
        ResourceHandler(
            vm.categoryResponse,
            onSuccess = {vm.clearForm()},
            successMessage = R.string.str_update_user)
    }
}