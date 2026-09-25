package com.gerardo.ecommerceappmvvm.data.dataSource.remote.service

import com.gerardo.ecommerceappmvvm.domain.model.Category
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface CategoriesService {


    @GET("categories") // http:// 192.168.137.1:3000/categories  -> GET
    suspend fun getCategories(): Response<List<Category>>


    @Multipart
    @POST("categories") // http:// 192.168.137.1:3000/categories  -> POST
    suspend fun create(
        @Part file: MultipartBody.Part? = null,
        @Part("name") name: RequestBody,
        @Part("description") description: RequestBody
    ): Response<Category>


    @PUT("categories/{id}")  // http:// 192.168.137.1:3000/categories/id  -> PUT
        suspend fun update(
        @Path("id") id: String,
        @Body category: Category

        ): Response<Category>

    @Multipart
    @PUT("categories/upload/{id}") // http:// 192.168.137.1:3000/categories/upload/id  -> PUT
    suspend fun updateWithImage(
        @Part file: MultipartBody.Part?,
        @Path("id") id: String,
        @Part("name") name: RequestBody,
        @Part("description") description: RequestBody
    ): Response<Category>

    @DELETE("categories/{id}")  // http:// 192.168.137.1:3000/categories/id  -> DELETE
    suspend fun delete(
        @Path("id") id: String
    ): Response<Unit>

}