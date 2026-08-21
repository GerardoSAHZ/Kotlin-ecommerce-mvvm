package com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl

import com.gerardo.ecommerceappmvvm.data.datastore.AuthDataStore
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthLocalDataSource
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import kotlinx.coroutines.flow.Flow

class AuthLocalDataSourceImpl constructor(private val authDataStore: AuthDataStore) :
    AuthLocalDataSource {

    override suspend fun saveSession(authResponse: AuthResponse) =
        authDataStore.saveUser(authResponse)

    override suspend fun logout() = authDataStore.delete()

    override suspend fun getSessionData(): Flow<AuthResponse> = authDataStore.getData()
}