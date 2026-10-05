package com.gerardo.ecommerceappmvvm.data.repository

import android.util.Log
import com.gerardo.ecommerceappmvvm.data.dataSource.local.CategoriesLocalDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.CategoriesRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.mapper.toCategory
import com.gerardo.ecommerceappmvvm.data.mapper.toCategoryEntity
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.domain.util.ResponseToRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import java.io.File
import javax.inject.Inject

class CategoriesRepositoryImpl @Inject constructor(
    private val remoteDataSource: CategoriesRemoteDataSource,
    private val localDataSource: CategoriesLocalDataSource
): CategoriesRepository {

    override suspend fun create(category: Category, file: File?): Resource<Category> = try {

        val response =
            ResponseToRequest.send(remoteDataSource.create(category = category, file = file))

        if (response is Resource.Success) {
            localDataSource.create(response.data.toCategoryEntity())
            Resource.Success(response.data)
        } else {
            Resource.Failure(
                (response as? Resource.Failure)?.message ?: "Error al crear la categoría"
            )
        }
    } catch (e: Exception) {
        //Log.e(TAG, "Error en create: ${e.message}")
        Resource.Failure(e.message ?: "Error de red al crear la categoría")
    }


    override fun getCategories(): Flow<Resource<List<Category>>> =flow {

        emit(Resource.Loading) //emite un valor de carga.
        try {
            val remoteResponse = ResponseToRequest.send(remoteDataSource.getCategories())

            if (remoteResponse is Resource.Success) {
                Log.d("CategoriesRepositoryImpl", "getCategories Data Remote:  $this")
                localDataSource.insertAll(remoteResponse.data.map { category -> category.toCategoryEntity() })

            } /*else if (remoteResponse is Resource.Failure) {
                emit(Resource.Failure(remoteResponse.message))
            }*/
        } catch (e: Exception) {
            Log.e("CategoriesRepositoryImpl", "Error de red: ${e.message}")
        }

        val localFlow = localDataSource.getCategories().map { entityList ->
            Log.d("CategoriesRepositoryImpl", "getCategories Data Local:  $this")
            Resource.Success(entityList.map { categoryEntity -> categoryEntity.toCategory() })

        }
        emitAll(localFlow)
    }.flowOn(Dispatchers.IO)



    /*   localDataSource.getCategories().collect{ categories -> //Inicia la recolección activa del flujo local. Cada vez que Room sufra un cambio o emita los datos existentes, este bloque recibirá la nueva lista de CategoryEntity.
           categories.run {
               if (isNotEmpty()){
                   Log.d("CategoriesRepositoryImpl", "getCategories Data Local:  $this")
                   emit(Resource.Success(map { categoryEntity -> categoryEntity.toCategory() })) //emite el valor de la lista de categorias. hacia quien este observando.
               }else{
                   ResponseToRequest.send(remoteDataSource.getCategories()).run {
                       when(this){
                           is Resource.Success -> {
                               Log.d("CategoriesRepositoryImpl", "getCategories Data Remote:  $this")
                               localDataSource.insertAll(data.map{ category -> category.toCategoryEntity()})
                               emit(Resource.Success(data))
                           }
                           else -> {}
                       }
                   }
               }
           }
       }
   }.flowOn(Dispatchers.IO)// garantiza que el flujo se ejecute en un subproceso de E/S y evita que se bloquee el hilo principal.
   override fun getCategories(): Flow<Resource<List<Category>>> = callbackFlow {
       trySend(ResponseToRequest.send(remoteDataSource.getCategories()))
       awaitClose {
           cancel()
       }
   }*/

    override suspend fun update(
        id: String,
        category: Category
    ): Resource<Category> =

        try {
            val response =
                ResponseToRequest.send(remoteDataSource.update(id = id, category = category))

            when (response) {
                is Resource.Success -> {
                    val updatedCategory = response.data
                    updatedCategory.run {
                        localDataSource.update(
                            id = id,
                            name = name,
                            description = description,
                            image = image ?: ""
                        )
                    }
                    Resource.Success(response.data)
                }

                is Resource.Failure -> {
                    Resource.Failure(response.message)
                }

                else -> Resource.Failure("Error desconocido al actualizar la categoria")
            }

        } catch (e: Exception) {
            Log.e("CategoriesRepositoryImpl", "Error de red: ${e.message}")
            Resource.Failure(e.message ?: "Error de red al actualizar la categoria")

        }



    override suspend fun updateWithImage(
        id: String,
        category: Category,
        file: File?
    ): Resource<Category> = ResponseToRequest.send( remoteDataSource.updateWithImage( id = id, category = category, file = file))

    override suspend fun delete(id: String): Resource<Unit> = try {

        val response = ResponseToRequest.send(remoteDataSource.delete(id = id))

        when (response) {
            is Resource.Success -> {
                localDataSource.delete(id)
                Resource.Success(Unit)
            }

            is Resource.Failure -> {
                Resource.Failure(response.message)
            }
            else -> Resource.Failure("Error desconocido al eliminar la categoria")
        }
    } catch (e: Exception) {
        Log.e("CategoriesRepositoryImpl", "Error crítico al eliminar: ${e.message}")
        Resource.Failure(e.message ?: "Error de red al eliminar la categoría")
    }

}