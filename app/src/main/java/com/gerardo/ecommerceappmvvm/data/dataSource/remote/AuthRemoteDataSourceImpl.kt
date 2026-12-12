package com.gerardo.ecommerceappmvvm.data.dataSource.remote

import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.AuthService
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import retrofit2.Response

// Al declarar private val authService, se inyecta la dependencia e implementa AuthRemoteDataSource.
class AuthRemoteDataSourceImpl(private val authService: AuthService) : AuthRemoteDataSource {

    override suspend fun login(email: String, password: String) = authService.login(email, password)

    override suspend fun register(user: User): Response<AuthResponse> = authService.register(user)
}
