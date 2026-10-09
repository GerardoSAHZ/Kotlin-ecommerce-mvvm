package com.gerardo.ecommerceappmvvm.data.dataSource.local

import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.AuthDataStore
import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.TokenManager
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class AuthLocalDataSourceImpl @Inject constructor(
    private val authDataStore: AuthDataStore,
    private val tokenManager: TokenManager) : AuthLocalDataSource {

    override suspend fun saveSession(authResponse: AuthResponse) {
        val accessToken = authResponse.accessToken?. replace("Bearer ", "")
        val refreshToken = authResponse.refreshToken

        if (accessToken.isNullOrBlank() || refreshToken.isNullOrBlank()) {
            throw IllegalArgumentException("La respuesta del servidor no contiene tokens válidos")
        }
        tokenManager.saveTokens(accessToken, refreshToken)
        authResponse.user?.let { user ->authDataStore.saveUser(user) }
    }


    override suspend fun updateSession(user: User) = authDataStore.updateUser(user)

    override suspend fun logout() {
        authDataStore.delete()
        tokenManager.clearTokens()
    }

    override suspend fun getSessionData(): Flow<AuthResponse> {
        return combine(
            authDataStore.getData(),
            tokenManager.getAccessTokenFlow(),
            tokenManager.getRefreshTokenFlow()
        ){
            authResponse, accessToken, refreshToken ->
            AuthResponse(
                user = authResponse,
                accessToken = accessToken,
                refreshToken = refreshToken
            )
        }
    }
}