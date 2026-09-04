package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast

@Composable
fun UpdateUser(updateResponse: Resource<User>?,
               onUpdateSuccess: (User) -> Unit
) {

    when (updateResponse) {

        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            LaunchedEffect(updateResponse) {
                onUpdateSuccess(updateResponse.data)
            }
            ShowToast(R.string.str_update_user)
        }

        is Resource.Failure -> {
            ShowToast(updateResponse.message)
        }
        else -> {
            if(updateResponse != null)  ShowToast(R.string.str_error_response )
        }
    }
}

