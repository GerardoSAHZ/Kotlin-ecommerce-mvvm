package com.gerardo.ecommerceappmvvm.data.dataSource.remote.service

import com.gerardo.ecommerceappmvvm.domain.model.User
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface UsersService {

    @PUT("users/{id}") // http:// 192.168.137.1:3000/users  -> POST
    suspend fun update(
        @Path("id") id: String,
        @Body user: User,
    ): Response<User>

    @Multipart
    @PUT("users/upload/{id}") // http:// 192.168.137.1:3000/users/upload/id  -> POST
    suspend fun updatewithImage(
        @Part file: MultipartBody.Part, // part para enviar archivos o imagenes
        @Path("id") id: String, // path para enviar parametros en la url
        @Part("name") name: RequestBody, // requestBody para enviar objetos complejos como User o cualquier otro objeto
        @Part("lastname") lastname: RequestBody,
        @Part("phone") phone: RequestBody,
    ): Response<User>
}
