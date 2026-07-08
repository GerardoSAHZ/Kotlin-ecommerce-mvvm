package com.gerardo.ecommerceappmvvm.domain.repository

import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Response


interface AuthRepository {

    suspend fun login(email: String, password: String): Response<User>

}