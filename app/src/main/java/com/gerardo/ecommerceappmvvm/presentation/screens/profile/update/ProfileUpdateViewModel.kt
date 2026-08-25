package com.gerardo.ecommerceappmvvm.presentation.screens.profile.update

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileUpdateViewModel @Inject constructor(private val authUseCase: AuthUseCase): ViewModel() {

    //region var
    var user by mutableStateOf<User?>(null)
    private set

    //endregion

    init {

    }

    //region profile fun


    //endregion
}