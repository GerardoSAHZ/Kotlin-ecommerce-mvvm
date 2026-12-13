package com.gerardo.ecommerceappmvvm.data.dataSource.remote

import android.util.Log
import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.TokenManager
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.model.RefreshTokenRequest
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.AuthService
import java.io.IOException
import java.net.HttpURLConnection
import javax.inject.Inject
import javax.inject.Provider
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

private const val MAX_AUTH_RETRIES = 3

class TokenAuthenticator
@Inject
constructor(
    private val tokenManager: TokenManager,
    private val authServiceProvider: Provider<AuthService>
) : Authenticator {
    private val tag = "TokenAuthenticator"

    @Suppress("TooGenericExceptionCaught", "ReturnCount")
    override fun authenticate(route: Route?, response: Response): Request? {
        // 1. Protecci├│n contra Bucles Infinitos en el endpoint de refresh
        if (response.request.url.encodedPath.contains("auth/refresh-token")) {
            Log.e(tag, "El propio endpoint de refresh devolvi├│ 401. Sesi├│n inv├ílida.")
            runBlocking { tokenManager.clearTokens() }
            return null
        }

        // 2. L├¡mite de reintentos para evitar bucles infinitos
        if (responseCount(response) >= MAX_AUTH_RETRIES) {
            Log.e(tag, "L├¡mite de reintentos alcanzado. Cerrando sesi├│n.")
            runBlocking { tokenManager.clearTokens() }
            return null
        }

        // 3. Sincronizaci├│n de Concurrencia
        val tokenAtRequestTime = runBlocking { tokenManager.getAccessToken() }

        synchronized(this) {
            val currentStoredToken = runBlocking { tokenManager.getAccessToken() }

            // Si el token ya cambi├│ mientras esper├íbamos el lock, reintentamos con el nuevo
            if (!currentStoredToken.isNullOrEmpty() && currentStoredToken != tokenAtRequestTime) {
                Log.d(tag, "El token ya fue refrescado por otra petici├│n. Reintentando...")
                return response.request.newBuilder()
                    .header("Authorization", "Bearer $currentStoredToken")
                    .build()
            }

            // 4. Ejecuci├│n del Refresh Token
            val refreshToken = runBlocking { tokenManager.getRefreshToken() }
            if (refreshToken.isNullOrEmpty()) {
                Log.e(tag, "No hay refresh token disponible. Cerrando sesi├│n.")
                runBlocking { tokenManager.clearTokens() }
                return null
            }

            return try {
                Log.d(tag, "Intentando refrescar token...")
                val refreshResponse =
                    runBlocking {
                        authServiceProvider.get().refreshToken(RefreshTokenRequest(refreshToken))
                    }

                if (refreshResponse.isSuccessful && refreshResponse.body() != null) {
                    val newTokens = refreshResponse.body()!!
                    Log.d(tag, "Token refrescado exitosamente.")

                    runBlocking {
                        tokenManager.saveTokens(newTokens.accessToken, newTokens.refreshToken)
                    }

                    response.request.newBuilder()
                        .header("Authorization", "Bearer ${newTokens.accessToken}")
                        .build()
                } else {
                    val code = refreshResponse.code()
                    Log.e(tag, "El servidor rechaz├│ el refresh token. C├│digo: $code")
                    // Solo borramos tokens si es un error de autenticaci├│n (400, 401, 403)
                    if (code in HttpURLConnection.HTTP_BAD_REQUEST..HttpURLConnection.HTTP_FORBIDDEN) {
                        runBlocking { tokenManager.clearTokens() }
                    }
                    null
                }
            } catch (e: IOException) {
                Log.e(tag, "Error de red durante el refresh: ${e.message}. No borramos tokens.")
                null // No borramos tokens en errores de conexi├│n
            } catch (e: Exception) {
                Log.e(tag, "Error inesperado durante el refresh: ${e.message}")
                null
            }
        }
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var priorResponse = response.priorResponse
        while (priorResponse != null) {
            count++
            priorResponse = priorResponse.priorResponse
        }
        return count
    }
}
