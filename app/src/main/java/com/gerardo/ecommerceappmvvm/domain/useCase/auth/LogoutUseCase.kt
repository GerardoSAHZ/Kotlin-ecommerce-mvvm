package com.gerardo.ecommerceappmvvm.domain.useCase.auth

import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository

class LogoutUseCase constructor(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.logout()
}
