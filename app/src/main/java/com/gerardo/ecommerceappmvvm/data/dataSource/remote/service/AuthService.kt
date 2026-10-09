package com.gerardo.ecommerceappmvvm.data.dataSource.remote.service

import com.gerardo.ecommerceappmvvm.data.dataSource.remote.model.RefreshTokenRequest
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.model.TokenResponse
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface AuthService {

    @FormUrlEncoded // sirve para enviar datos al servidor en un formato específico como application/x-www-form-urlencoded). Cuando vas a enviar datos sencillos y sueltos
    @POST("auth/login") // http:// 192.168.137.1:3000/auth/login  -> POST
    suspend fun login(
        @Field("email") email: String,
        @Field("password") password: String,
    ): Response<AuthResponse>

    @POST("auth/register") // http:// 192.168.137.1:3000/auth/register  -> POST
    suspend fun register(
        @Body user: User
    ): Response<AuthResponse>

    @POST("auth/refresh-token")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<TokenResponse>
}


/*
@Field se usa para enviar datos al servidor en un formato específico como application/x-www-form-urlencoded). Cuando vas a enviar datos sencillos y sueltos
@Body Usalo cuando vas a enviar objetos complejos.
 */