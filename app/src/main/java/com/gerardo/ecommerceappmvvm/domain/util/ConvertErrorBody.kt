package com.gerardo.ecommerceappmvvm.domain.util

import android.util.Log
import com.gerardo.ecommerceappmvvm.domain.model.ErrorResponse
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.ResponseBody

object ConvertErrorBody {
    fun convertErrorBody(errorBody: ResponseBody?): ErrorResponse? {
        return try {
            errorBody?.source()?.let { // source obtiene el origen de esos datos (usando Okio, que es la librería que usa Retrofit internamente).
                val moshi =
                    Moshi.Builder().addLast(
                        KotlinJsonAdapterFactory()
                    ).build() // Configura Moshi para entender las clases de Kotlin.
                val moshiAdapter =
                    moshi.adapter(
                        ErrorResponse::class.java
                    ) // Le dice a Moshi: "Oye, toma este JSON que viene del servidor y conviértelo en un objeto de tipo ErrorResponse".
                moshiAdapter.fromJson(it) // Ejecuta la conversión real del flujo de datos a tu clase definida.
            }
        } catch (e: Exception) {
            Log.d("ConvertErrorBody", "Error: ${e.message}")
            null
        }
    }
}
