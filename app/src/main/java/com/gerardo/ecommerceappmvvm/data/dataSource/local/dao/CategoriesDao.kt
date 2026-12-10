package com.gerardo.ecommerceappmvvm.data.dataSource.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.gerardo.ecommerceappmvvm.data.dataSource.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoriesDao { // contendra los metodos para acceder a la base de datos.

    //region Queries

    @Insert(
        onConflict = OnConflictStrategy.REPLACE
    ) // si la clave primaria ya existe, se reemplaza. Si no existe, se inserta. Esto es para evitar duplicados.
    suspend fun insert(category: CategoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(categories: List<CategoryEntity>)

    @Query("SELECT * FROM categories")
    fun getCategories(): Flow<List<CategoryEntity>> // con flow se puede obtener los datos en tiempo real de forma asincrona y reactiva, por lo tanto se puede actualizar la vista automaticamente.

    @Query("UPDATE categories SET name = :name, description = :description, image = :image WHERE id = :id")
    suspend fun update(id: String, name: String, description: String, image: String)

    @Query("DELETE FROM categories WHERE id = :id")
    suspend fun delete(id: String)

    //endregion
}
