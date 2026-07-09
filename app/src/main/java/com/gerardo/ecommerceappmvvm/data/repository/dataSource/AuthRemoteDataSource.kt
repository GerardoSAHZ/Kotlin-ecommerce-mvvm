package com.gerardo.ecommerceappmvvm.data.repository.dataSource

import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import retrofit2.Response

interface AuthRemoteDataSource {
    suspend fun login(email: String, password: String): Response<AuthResponse>
}