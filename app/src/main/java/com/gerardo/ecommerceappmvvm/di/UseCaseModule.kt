package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.GetSessionDataUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LoginUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LogoutUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.RegisterUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.SaveSessionUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object UseCaseModule {

    @Provides
    @Singleton
    fun provideAuthUseCase(authRepository: AuthRepository) = AuthUseCase(
        login = LoginUseCase(authRepository),
        register = RegisterUseCase(authRepository),
        saveSession = SaveSessionUseCase(authRepository),
        logout = LogoutUseCase(authRepository),
        getSessionData = GetSessionDataUseCase(authRepository)
    )
}