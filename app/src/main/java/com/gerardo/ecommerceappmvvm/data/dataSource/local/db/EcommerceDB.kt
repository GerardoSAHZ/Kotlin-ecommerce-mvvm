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
// Clase abstracta que extiende de RoomDatabase; le indica a Room cÃ³mo proveer acceso al DAO.
abstract class EcommerceDB : RoomDatabase() {

    // DAO para Category: interfaz con los mÃ©todos para acceder a la base de datos.
    abstract fun categoriesDao(): CategoriesDao
}

// CategoriesDao Es  la interfaz donde definiste las consultas SQL
// Se usa abstract porque solo define la estructura (el contrato);
// Room genera la implementacion en tiempo de compilacion.
// Se usa abstract porque solo define la estructura (el contrato);
