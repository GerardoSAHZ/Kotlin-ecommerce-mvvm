package com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl

import com.gerardo.ecommerceappmvvm.data.repository.dataSource.UsersRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.service.UsersService
import com.gerardo.ecommerceappmvvm.domain.model.User
import retrofit2.Response


class UsersRemoteDataSourceImpl(private val usersService: UsersService): UsersRemoteDataSource {  //Al declarar private val usersService, estás "inyectando" una dependencia y implementando la interfaz UsersRemoteDataSource.

    override suspend fun update(id: String, user: User): Response<User> {
        return usersService.update(id,user)
    }
}