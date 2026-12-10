package com.gerardo.ecommerceappmvvm.domain.useCase.users

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.UsersRepository

class UpdateUserUseCase(private val repository: UsersRepository) {
    suspend operator fun invoke(id: String, user: User) = repository.update(id, user)
}
