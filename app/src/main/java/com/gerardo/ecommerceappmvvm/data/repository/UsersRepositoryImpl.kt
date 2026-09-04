package com.gerardo.ecommerceappmvvm.data.repository


import com.gerardo.ecommerceappmvvm.data.repository.dataSource.UsersRemoteDataSource
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.UsersRepository
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.domain.util.ResponseToRequest
import java.io.File
import javax.inject.Inject


class UsersRepositoryImpl @Inject constructor(
    private val usersRemoteDataSource: UsersRemoteDataSource): UsersRepository {


    //endregion
    override suspend fun update(id: String, user: User): Resource<User> =
        ResponseToRequest.send(usersRemoteDataSource.update(id,user))

    override suspend fun updatewithImage( id: String,  user: User, file: File): Resource<User> =
        ResponseToRequest.send(usersRemoteDataSource.updatewithImage(id,user,file))

}