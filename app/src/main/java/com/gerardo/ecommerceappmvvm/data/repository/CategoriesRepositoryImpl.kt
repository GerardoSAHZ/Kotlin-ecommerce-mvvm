package com.gerardo.ecommerceappmvvm.data.repository

import com.gerardo.ecommerceappmvvm.data.repository.dataSource.CategoriesRemoteDataSource
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.domain.util.ResponseToRequest
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.io.File
import javax.inject.Inject

class CategoriesRepositoryImpl @Inject constructor(
    private val categoriesRemoteDataSource: CategoriesRemoteDataSource
): CategoriesRepository {

    override suspend fun create(category: Category, file: File?): Resource<Category> = ResponseToRequest.send(
        categoriesRemoteDataSource.create(category = category, file = file )
    )

    override fun getCategories(): Flow<Resource<List<Category>>> = callbackFlow {
        trySend(ResponseToRequest.send(categoriesRemoteDataSource.getCategories()))
        awaitClose {
            cancel()
        }
    }

    override suspend fun update(
        id: String,
        category: Category
    ): Resource<Category> = ResponseToRequest.send( categoriesRemoteDataSource.update( id = id, category = category))

    override suspend fun updateWithImage(
        id: String,
        category: Category,
        file: File?
    ): Resource<Category> = ResponseToRequest.send( categoriesRemoteDataSource.updateWithImage( id = id, category = category, file = file))

    override suspend fun delete(id: String): Resource<Unit> {
        TODO("Not yet implemented")
    }

}