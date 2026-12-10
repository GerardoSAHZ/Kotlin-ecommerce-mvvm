package com.gerardo.ecommerceappmvvm.domain.repository

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import java.io.File

interface UsersRepository {
    suspend fun update(id: String, user: User): Resource<User>

    suspend fun updatewithImage(id: String, user: User, file: File): Resource<User>
}
