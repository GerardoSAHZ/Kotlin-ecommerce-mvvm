package com.gerardo.ecommerceappmvvm.data.repository

import com.gerardo.ecommerceappmvvm.data.dataSource.local.AuthLocalDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.domain.util.ResponseToRequest
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl
@Inject
constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val authLocalDataSource: AuthLocalDataSource
) : AuthRepository {
    override suspend fun login(email: String, password: String): Resource<AuthResponse> =
        ResponseToRequest.send(authRemoteDataSource.login(email, password))

    override suspend fun register(user: User): Resource<AuthResponse> = ResponseToRequest.send(authRemoteDataSource.register(user))

    //region Local
    override suspend fun saveSession(authResponse: AuthResponse) = authLocalDataSource.saveSession(authResponse)

    override suspend fun logout() = authLocalDataSource.logout()

    override fun getSessionData(): Flow<AuthResponse> = authLocalDataSource.getSessionData()

    override suspend fun updateSession(user: User) = authLocalDataSource.updateSession(user)

    //endregion
}
