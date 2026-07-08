package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.repository.AuthRepositoryImpl
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl.AuthRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.service.AuthService
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LoginUseCase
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
    fun provideAuthRepository(authRemoteDataSource: AuthRemoteDataSource): AuthRepository = AuthRepositoryImpl(authRemoteDataSource)

}