package com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl

import com.gerardo.ecommerceappmvvm.data.repository.dataSource.UsersRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.UsersService
import com.gerardo.ecommerceappmvvm.domain.model.User
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Response
import java.io.File


class UsersRemoteDataSourceImpl(private val usersService: UsersService): UsersRemoteDataSource {  //Al declarar private val usersService, estás "inyectando" una dependencia y implementando la interfaz UsersRemoteDataSource.

    override suspend fun update(id: String, user: User): Response<User> {
        return usersService.update(id,user)
    }

    override suspend fun updatewithImage( id: String, user: User,file: File): Response<User> {
        val connection = file.toURI().toURL().openConnection()
        val mimeType = connection.contentType
        val contentType = "text/plain"
        val requestFile = file.asRequestBody(mimeType.toMediaTypeOrNull())
        val fileFormData = MultipartBody.Part.createFormData("file", file.name, requestFile)
        val nameData = user.name.toRequestBody(contentType.toMediaTypeOrNull())
        val lastnameData = user.lastname.toRequestBody(contentType.toMediaTypeOrNull())
        val phoneData = user.phone.toRequestBody(contentType.toMediaTypeOrNull())
        return usersService.updatewithImage( fileFormData,id,nameData,lastnameData,phoneData)
    }
}