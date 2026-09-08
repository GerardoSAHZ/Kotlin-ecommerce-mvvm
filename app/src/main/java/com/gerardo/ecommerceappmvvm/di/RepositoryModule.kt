package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.repository.AuthRepositoryImpl
import com.gerardo.ecommerceappmvvm.data.repository.CategoriesRepositoryImpl
import com.gerardo.ecommerceappmvvm.data.repository.UsersRepositoryImpl
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import com.gerardo.ecommerceappmvvm.domain.repository.UsersRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
      impl: AuthRepositoryImpl
    ): AuthRepository


    @Binds
    @Singleton
    abstract fun bindUsersRepository(
        impl: UsersRepositoryImpl
    ): UsersRepository

    @Binds
    @Singleton
    abstract fun bindCategoriesRepository(
        impl: CategoriesRepositoryImpl
    ): CategoriesRepository

}