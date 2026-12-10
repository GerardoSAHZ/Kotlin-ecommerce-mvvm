package com.gerardo.ecommerceappmvvm.data.dataSource.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gerardo.ecommerceappmvvm.data.dataSource.local.dao.CategoriesDao
import com.gerardo.ecommerceappmvvm.data.dataSource.local.entity.CategoryEntity

@Database(
    entities = [CategoryEntity::class],
    version = 1, // version de la base de datos
    exportSchema = false
)
abstract class EcommerceDB : RoomDatabase() { // Clase abstracta que extiende de RoomDatabase, le indica a Room cómo proporcionarle a tu aplicación el acceso al DAO

    abstract fun categoriesDao(): CategoriesDao // DAO para la entidad Category Data Access Object, es una interfaz que contiene los metodos para acceder a la base de datos.
}

// CategoriesDao Es  la interfaz donde definiste las consultas SQL
// Se usa abstract porque tú solo defines la estructura (el contrato) y Room genera todoel código de implementación en tiempo de compilación.
