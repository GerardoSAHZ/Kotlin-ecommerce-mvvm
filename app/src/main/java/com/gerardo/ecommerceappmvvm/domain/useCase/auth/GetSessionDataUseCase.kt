package com.gerardo.ecommerceappmvvm.domain.useCase.auth

import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository

class GetSessionDataUseCase constructor(private val repository: AuthRepository) {

    suspend operator fun invoke() = repository.getSessionData()
}