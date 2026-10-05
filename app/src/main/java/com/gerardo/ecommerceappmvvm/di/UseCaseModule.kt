package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import com.gerardo.ecommerceappmvvm.domain.repository.UsersRepository
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.GetSessionDataUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LoginUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LogoutUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.RegisterUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.SaveSessionUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.UpdateSessionUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.CategoriesUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.CreateCategoryUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.DeleteCategoryUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.GetCategoriesUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.UpdateCategoryUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.categories.UpdateCategoryWithImageUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.users.UpdateUserUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.users.UpdateUserWithImageUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.users.UsersUseCase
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
        updateSession = UpdateSessionUseCase(authRepository),
        logout = LogoutUseCase(authRepository),
        getSessionData = GetSessionDataUseCase(authRepository)
    )

    @Provides
    @Singleton
    fun provideUsersUseCase(usersRespository: UsersRepository) = UsersUseCase(
        updateUser = UpdateUserUseCase(usersRespository),
        updateUserWithImage = UpdateUserWithImageUseCase(usersRespository)
    )

    @Provides
    @Singleton
    fun provideCategoriesUseCase(categoriesRepository: CategoriesRepository) = CategoriesUseCase(
        createCategory = CreateCategoryUseCase(categoriesRepository),
        getCategories = GetCategoriesUseCase(categoriesRepository),
        update = UpdateCategoryUseCase(categoriesRepository),
        updateWithImage = UpdateCategoryWithImageUseCase(categoriesRepository),
        delete = DeleteCategoryUseCase(categoriesRepository)
    )
}