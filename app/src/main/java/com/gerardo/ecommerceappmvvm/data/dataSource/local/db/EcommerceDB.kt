package com.gerardo.ecommerceappmvvm.data.dataSource.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gerardo.ecommerceappmvvm.data.dataSource.local.dao.CategoriesDao
import com.gerardo.ecommerceappmvvm.data.dataSource.local.entity.CategoryEntity

@Database(
    entities = [CategoryEntity::class],
    // version de la base de datos
    version = 1,
    exportSchema = false
)
// Clase abstracta que extiende de RoomDatabase; le indica a Room cómo proveer acceso al DAO.
abstract class EcommerceDB : RoomDatabase() {

    // DAO para Category: interfaz con los métodos para acceder a la base de datos.
    abstract fun categoriesDao(): CategoriesDao
}

// CategoriesDao Es  la interfaz donde definiste las consultas SQL
// Se usa abstract porque tú solo defines la estructura (el contrato) y Room genera todoel código de implementación en tiempo de compilación.
