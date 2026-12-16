package com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

@Singleton
class TokenManager
@Inject
constructor(
    private val dataStore: DataStore<Preferences>
) {
    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }

    // Exponemos un Flow para observar si el usuario está autenticado en la UI / ViewModels
    val isAuthenticatedFlow: Flow<Boolean> =
        dataStore.data
            .map { preferences ->
                !preferences[ACCESS_TOKEN].isNullOrEmpty()
            }

    // Versiones suspendidas para ViewModels y UseCases
    fun getAccessTokenFlow(): Flow<String?> {
        return dataStore.data
            .catch { exception ->
                if (exception is Exception) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                preferences[ACCESS_TOKEN]
            }
    }

    fun getRefreshTokenFlow(): Flow<String?> {
        return dataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences -> preferences[REFRESH_TOKEN] }
    }

    suspend fun getAccessToken(): String? {
        return getAccessTokenFlow().firstOrNull()
    }

    suspend fun getRefreshToken(): String? {
        return getRefreshTokenFlow().firstOrNull()
    }

    // Versiones sincrónicas para el OkHttp Authenticator.
    // Como el Authenticator de OkHttp se ejecuta en hilos de fondo,
    // runBlocking es la forma correcta de obtener el valor de DataStore aquí.
    fun getAccessTokenSync(): String? = runBlocking { getAccessToken() }

    fun getRefreshTokenSync(): String? = runBlocking { getRefreshToken() }

    suspend fun saveTokens(accessToken: String, refreshToken: String) {
        dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN] = accessToken
            preferences[REFRESH_TOKEN] = refreshToken
        }
    }

    suspend fun clearTokens() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
