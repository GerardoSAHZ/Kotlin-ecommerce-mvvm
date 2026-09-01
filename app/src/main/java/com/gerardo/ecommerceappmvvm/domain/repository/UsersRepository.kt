package com.gerardo.ecommerceappmvvm.domain.repository

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Resource

interface UsersRepository {

    suspend fun update(id: String, user: User): Resource<User>
}