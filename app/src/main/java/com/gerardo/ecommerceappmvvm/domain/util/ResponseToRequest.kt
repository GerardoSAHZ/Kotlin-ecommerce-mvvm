package com.gerardo.ecommerceappmvvm.domain.util

import android.util.Log
import com.gerardo.ecommerceappmvvm.domain.model.ErrorResponse
import okio.IOException
import retrofit2.HttpException
import retrofit2.Response

object ResponseToRequest {
    @Suppress("TooGenericExceptionCaught")
    fun <T> send(result: Response<T>): Resource<T> { // fun generica que recibiera cualquier tipo de Response y Retornara un Resource

        return try {
            val body = result.body()

            if (result.isSuccessful && body != null) { // 201
                Resource.Success(body)
            } else {
                val errorResponse: ErrorResponse? = ConvertErrorBody.convertErrorBody(result.errorBody())
                Resource.Failure(errorResponse?.message ?: "Error desconocido")
            }
        } catch (e: HttpException) {
            Log.e(TAG, "HTTP error", e)
            Resource.Failure(e.message ?: "Error desconocido en la peticion Http")
        } catch (e: IOException) {
            Log.e(TAG, "Network error", e)
            Resource.Failure("Verifica tu conexion a internet")
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error", e)
            Resource.Failure(e.message ?: "Error desconocido")
        }
    }

    private const val TAG = "ResponseToRequest"
}
