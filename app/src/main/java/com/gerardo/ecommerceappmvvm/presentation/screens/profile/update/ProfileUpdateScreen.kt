package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.presentation.components.DefaultTopBar
import com.gerardo.ecommerceappmvvm.presentation.components.DialogCapturePicture
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components.ProfileUpdateContent
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components.ProfileUpdateContentActions
import com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components.UpdateUser

@SuppressLint("ContextCastToActivity")
@Composable
fun ProfileUpdateScreen(onBackClick: () -> Unit, vm: ProfileUpdateViewModel = hiltViewModel()) {
    //region vars
    val stateDialog = remember { mutableStateOf(false) }
    vm.resultingActivityHandler.handle()
    //endregion

    Scaffold(
        topBar = {
            DefaultTopBar(
                title = stringResource(id = R.string.str_update_profile),
                upAvailable = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        ProfileUpdateContent(
            paddingValues = paddingValues,
            state = vm.state,
            actions =
            ProfileUpdateContentActions(
                onNameInput = vm::onNameInput,
                onLastnameInput = vm::onLastnameInput,
                onPhoneInput = vm::onPhoneInput,
                onOpenDialog = { stateDialog.value = true },
                onUpdateClick = vm::onUpdate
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
        UpdateUser(vm.updateResponse, onUpdateSuccess = { updateUser ->
            vm.updateUserSession(userResponse = updateUser)
        })
    }
}
