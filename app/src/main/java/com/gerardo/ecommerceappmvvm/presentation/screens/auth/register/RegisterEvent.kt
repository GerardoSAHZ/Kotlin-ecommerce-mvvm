package com.gerardo.ecommerceappmvvm.presentation.screens.auth.register

import androidx.annotation.StringRes

sealed class RegisterEvent {
    data object RegisterSuccess : RegisterEvent()

    data class ShowError(val message: String) : RegisterEvent()

    data class ShowErrorRes(
        @StringRes val messageResId: Int
    ) : RegisterEvent()
}
