package com.gerardo.ecommerceappmvvm.data.dataSource.local

import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.AuthDataStore
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthLocalDataSourceImpl @Inject constructor(private val authDataStore: AuthDataStore) :
    AuthLocalDataSource {

    override suspend fun saveSession(authResponse: AuthResponse) =
        authDataStore.saveUser(authResponse)

    override suspend fun updateSession(user: User) = authDataStore.updateUser(user)

    override suspend fun logout() = authDataStore.delete()

    override suspend fun getSessionData(): Flow<AuthResponse> = authDataStore.getData()
}