package com.gerardo.ecommerceappmvvm.data.repository

import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.ErrorResponse
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.util.ConvertErrorBody
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import okio.IOException
import retrofit2.HttpException


class AuthRepositoryImpl(private val authRemoteDataSource: AuthRemoteDataSource): AuthRepository {

    override suspend fun login(email: String,password: String ): Resource<AuthResponse> {
        return try {
            val result = authRemoteDataSource.login(email, password)
            val body = result.body()
            if (result.isSuccessful && body != null){ //201
                Resource.Success(body)
            }else{
                val errorResponse: ErrorResponse? = ConvertErrorBody.convertErrorBody(result.errorBody())
                Resource.Failure(errorResponse?.message ?: "Error desconocido")
            }
        } catch (e: HttpException){
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido en la peticion Http")
        }catch (e: IOException){
            e.printStackTrace()
            Resource.Failure("Verifica tu conexion a internet")
        }catch (e: Exception){
            e.printStackTrace()
            Resource.Failure(e.message ?: "Error desconocido")
        }
    }


}