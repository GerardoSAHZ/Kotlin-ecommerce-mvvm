package com.gerardo.ecommerceappmvvm.domain.repository

import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import kotlinx.coroutines.flow.Flow


interface AuthRepository {

    //region Remote
    suspend fun login(email: String, password: String): Resource<AuthResponse>
    suspend fun register(user: User): Resource<AuthResponse>

    //endregion

    //region Local
    suspend fun saveSession(authResponse: AuthResponse)
    suspend fun logout()
    suspend fun getSessionData(): Flow<AuthResponse>
    suspend fun updateSession(user: User)
    //endregion
}