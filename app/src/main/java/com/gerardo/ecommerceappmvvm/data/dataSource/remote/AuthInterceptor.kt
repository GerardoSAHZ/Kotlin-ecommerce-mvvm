package com.gerardo.ecommerceappmvvm.data.dataSource.remote

import com.gerardo.ecommerceappmvvm.core.Config
import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.TokenManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val url = request.url.toString()

        // SOLO añade el token si la petición va a TU servidor
        if (!url.contains(Config.BASE_URL)) {
            return chain.proceed(request)
        }
        val token = runBlocking { tokenManager.getAccessToken() }

        val requestBuilder = request.newBuilder()
        if (!token.isNullOrEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }

        return chain.proceed(requestBuilder.build())
    }
}