package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.data.dataSource.remote.AuthRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.CategoriesRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.UsersRemoteDataSource
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.AuthRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.CategoriesRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.UsersRemoteDataSourceImpl
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.AuthService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.CategoriesService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.UsersService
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