package com.gerardo.ecommerceappmvvm.domain.useCase.auth

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository

class RegisterUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(user: User) = authRepository.register(user)
}
