package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.annotation.StringRes
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph

sealed class RolesEvent {
    data class NavigateToRole(val destination: AppGraph) : RolesEvent()

    data object SessionUnavailable : RolesEvent()

    data class ShowErrorRes(
        @StringRes val messageResId: Int
    ) : RolesEvent()
}
