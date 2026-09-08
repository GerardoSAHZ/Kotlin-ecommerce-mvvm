package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.repository.dataSource.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.CategoriesRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.repository.dataSource.UsersRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl.AuthRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl.CategoriesRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.repository.dataSourceImpl.UsersRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.service.AuthService
import com.gerardo.ecommerceappmvvm.data.service.CategoriesService
import com.gerardo.ecommerceappmvvm.data.service.UsersService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object RemoteDataModule {

    @Provides
    @Singleton
    fun provideAuthRemoteDataSource(authService: AuthService): AuthRemoteDataSource = AuthRemoteDataSourceImpl(authService)
    //"Hilt, cuando cualquier otra clase de la app (como un Repositorio) te pida la interfaz AuthRemoteDataSource, tú dale un objeto de tipo AuthRemoteDataSourceImpl".

     @Provides
     @Singleton
     fun provideUsersRemoteDataSource(usersService: UsersService): UsersRemoteDataSource =
         UsersRemoteDataSourceImpl(usersService)

    @Provides
    @Singleton
    fun provideCategoriesRemoteDataSource(categoriesService: CategoriesService): CategoriesRemoteDataSource =
        CategoriesRemoteDataSourceImpl(categoriesService)

}