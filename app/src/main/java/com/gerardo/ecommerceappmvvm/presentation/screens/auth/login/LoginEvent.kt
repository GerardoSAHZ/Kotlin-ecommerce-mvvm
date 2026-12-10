package com.gerardo.ecommerceappmvvm.presentation.screens.auth.login

import androidx.annotation.StringRes

sealed class LoginEvent {
    data object NavigateToSingleRole : LoginEvent()

    data object NavigateToRolesSelection : LoginEvent()

    data class ShowError(val message: String) : LoginEvent()

    data class ShowErrorRes(
        @StringRes val messageResId: Int
    ) : LoginEvent()
}
