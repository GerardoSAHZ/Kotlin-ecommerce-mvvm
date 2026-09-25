package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.dataSource.local.AuthLocalDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.local.AuthLocalDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.dataSource.local.CategoriesLocalDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.local.CategoriesLocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

abstract class LocalDataModule {

    @Binds
    @Singleton
    abstract fun bindAuthLocalDataSource(
        impl: AuthLocalDataSourceImpl
    ): AuthLocalDataSource

    @Binds
    @Singleton
    abstract fun bindCategoriesLocalDataSource(
        impl: CategoriesLocalDataSourceImpl
    ): CategoriesLocalDataSource
}