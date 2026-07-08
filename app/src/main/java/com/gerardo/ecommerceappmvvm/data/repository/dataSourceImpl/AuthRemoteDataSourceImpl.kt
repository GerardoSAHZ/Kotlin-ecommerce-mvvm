package com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl

import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.service.AuthService


class AuthRemoteDataSourceImpl(private val authService: AuthService): AuthRemoteDataSource {  //Al declarar private val authService, estás "inyectando" una dependencia y implementando la interfaz AuthRemoteDataSource.
    override suspend fun login(email: String, password: String) = authService.login(email, password)
}