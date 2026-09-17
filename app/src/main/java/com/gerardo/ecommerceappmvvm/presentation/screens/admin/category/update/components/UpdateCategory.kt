package com.gerardo.ecommerceappmvvm.presentation.screens.admin.category.update.components


import androidx.compose.runtime.Composable
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.components.ProgressBar
import com.gerardo.ecommerceappmvvm.presentation.components.ShowToast

@Composable
fun UpdateCategory(
    categoryResponse: Resource<Category>?,
    onUpdateSuccess: () -> Unit
) {

    when (categoryResponse) {

        Resource.Loading -> ProgressBar()

        is Resource.Success -> {
            ShowToast(R.string.str_update_user)
            onUpdateSuccess()
        }

        is Resource.Failure -> {
            ShowToast(categoryResponse.message)
        }
        else -> {
            if(categoryResponse != null)  ShowToast(R.string.str_error_response )
        }
    }
}

