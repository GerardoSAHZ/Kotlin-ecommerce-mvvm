package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update.components


import androidx.compose.runtime.Composable
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast

@Composable
fun UpdateUser(updateResponse: Resource<User>?) {

    when (updateResponse) {

        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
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

