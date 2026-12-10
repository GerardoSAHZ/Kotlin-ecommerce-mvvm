package com.gerardo.ecommerceappmvvm.data.dataSource.local

import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthLocalDataSource {
    suspend fun saveSession(authResponse: AuthResponse)

    suspend fun updateSession(user: User)

    suspend fun logout()

    fun getSessionData(): Flow<AuthResponse>
}
