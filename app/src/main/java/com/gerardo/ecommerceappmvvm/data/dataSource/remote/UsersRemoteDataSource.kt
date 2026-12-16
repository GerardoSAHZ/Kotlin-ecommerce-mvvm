package com.gerardo.ecommerceappmvvm.data.dataSource.remote

import com.gerardo.ecommerceappmvvm.domain.model.User
import java.io.File
import retrofit2.Response

interface UsersRemoteDataSource {
    suspend fun update(id: String, user: User): Response<User>

    suspend fun updatewithImage(id: String, user: User, file: File): Response<User>
}
