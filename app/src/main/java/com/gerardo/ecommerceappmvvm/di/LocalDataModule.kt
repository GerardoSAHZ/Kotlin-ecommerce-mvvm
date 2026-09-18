package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.AuthDataStore
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthLocalDataSource
import com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl.AuthLocalDataSourceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object LocalDataModule {

    @Provides
    @Singleton
    fun provideAuthLocalDataSource(authDataStore: AuthDataStore): AuthLocalDataSource = AuthLocalDataSourceImpl(authDataStore)
}