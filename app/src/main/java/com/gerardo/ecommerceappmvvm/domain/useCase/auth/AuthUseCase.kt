package com.gerardo.ecommerceappmvvm.domain.useCase.auth

data class AuthUseCase(
    val login: LoginUseCase,
    val register: RegisterUseCase,
    val saveSession: SaveSessionUseCase,
    val updateSession: UpdateSessionUseCase,
    val logout: LogoutUseCase,
    val getSessionData: GetSessionDataUseCase
)
