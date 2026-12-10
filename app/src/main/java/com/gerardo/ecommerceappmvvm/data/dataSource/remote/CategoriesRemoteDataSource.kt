package com.gerardo.ecommerceappmvvm.data.dataSource.remote

import com.gerardo.ecommerceappmvvm.domain.model.Category
import java.io.File
import retrofit2.Response

interface CategoriesRemoteDataSource {
    suspend fun getCategories(): Response<List<Category>>

    suspend fun create(category: Category, file: File?): Response<Category>

    suspend fun update(id: String, category: Category): Response<Category>

    suspend fun updateWithImage(id: String, category: Category, file: File?): Response<Category>

    suspend fun delete(id: String): Response<Unit>
}
