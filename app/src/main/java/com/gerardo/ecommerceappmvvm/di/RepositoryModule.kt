package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.repository.AuthRepositoryImpl
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthLocalDataSource
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(
        authRemoteDataSource: AuthRemoteDataSource,
        authLocalDataSource: AuthLocalDataSource
    ): AuthRepository = AuthRepositoryImpl(authRemoteDataSource, authLocalDataSource)

}