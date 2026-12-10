package com.gerardo.ecommerceappmvvm.domain.useCase.users

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.UsersRepository
import java.io.File

class UpdateUserWithImageUseCase(private val repository: UsersRepository) {
    suspend operator fun invoke(id: String, user: User, file: File) = repository.updatewithImage(id, user, file)
}
