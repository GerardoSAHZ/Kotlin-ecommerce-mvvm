package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.create.components


import androidx.compose.runtime.Composable
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast

@Composable
fun CreateCategory(
    categoryResponse: Resource<Category>?,
    onCreateSuccess: () -> Unit
) {

    when (categoryResponse) {

        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            ShowToast(R.string.str_update_user)
            onCreateSuccess()
        }

        is Resource.Failure -> {
            ShowToast(categoryResponse.message)
        }
        else -> {
            if(categoryResponse != null)  ShowToast(R.string.str_error_response )
        }
    }
}

