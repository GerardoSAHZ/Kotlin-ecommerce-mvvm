package com.gerardo.ecommerceappmvvm.domain.util

import android.util.Log
import com.gerardo.ecommerceappmvvm.domain.model.ErrorResponse
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.ResponseBody

object ConvertErrorBody {
    @Suppress("TooGenericExceptionCaught")
    fun convertErrorBody(errorBody: ResponseBody?): ErrorResponse? {
        return try {
            // source() obtiene el origen de los datos (Okio, usado por Retrofit).
            errorBody?.source()?.let {
                val moshi =
                    Moshi.Builder().addLast(
                        KotlinJsonAdapterFactory()
                    ).build() // Configura Moshi para entender clases Kotlin.
                val moshiAdapter =
                    moshi.adapter(ErrorResponse::class.java)
                moshiAdapter.fromJson(it)
            }
        } catch (e: Exception) {
            Log.d("ConvertErrorBody", "Error: ${e.message}")
            null
        }
    }
}
