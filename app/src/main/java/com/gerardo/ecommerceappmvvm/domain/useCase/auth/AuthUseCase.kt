package com.gerardo.ecommerceappmvvm.domain.useCase.auth

data class AuthUseCase(
    val login: LoginUseCase,
    val register: RegisterUseCase,
    val saveSession: SaveSessionUseCase,
    val logout: LogoutUseCase,
    val getSessionData: GetSessionDataUseCase
)
