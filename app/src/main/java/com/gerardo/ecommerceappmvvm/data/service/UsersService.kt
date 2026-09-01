package com.gerardo.ecommerceappmvvm.data.service

import com.gerardo.ecommerceappmvvm.domain.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.PUT
import retrofit2.http.Path

interface UsersService {

    @PUT("users/{id}") // http:// 192.168.137.1:3000/users  -> POST
    suspend fun update(
        @Path("id") id: String,
        @Body user: User,
    ): Response<User>
}
