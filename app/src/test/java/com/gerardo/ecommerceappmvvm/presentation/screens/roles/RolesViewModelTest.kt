package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import app.cash.turbine.test
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.GetSessionDataUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LoginUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.LogoutUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.RegisterUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.SaveSessionUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.UpdateSessionUseCase
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppRoutes
import com.gerardo.ecommerceappmvvm.util.MainDispatcherRule
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class RolesViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `sesion valida carga los roles y desactiva el loading`() = runTest {
        val roles = listOf(
            Rol(id = "1", name = "CLIENT", route = AppRoutes.CLIENT),
            Rol(id = "2", name = "ADMIN", route = AppRoutes.ADMIN)
        )
        val vm = createViewModel(
            AuthResponse(accessToken = "token", user = User(roles = roles))
        )

        val state = vm.uiState.first()

        assertEquals(roles, state.roles)
        assertFalse(state.isLoading)
    }

    @Test
    fun `sin sesion avisa y mantiene el loading hasta salir de la pantalla`() = runTest {
        val sessionReady = CompletableDeferred<Unit>()
        val vm = createViewModel(flow { sessionReady.await() })

        vm.eventFlow.test {
            sessionReady.complete(Unit)

            assertEquals(RolesEvent.SessionUnavailable, awaitItem())
            expectNoEvents()
        }
        assertTrue(vm.uiState.first().isLoading)
    }

    @Test
    fun `token en blanco se trata como sesion no disponible`() = runTest {
        val sessionReady = CompletableDeferred<Unit>()
        val vm = createViewModel(flow {
            sessionReady.await()
            emit(AuthResponse(accessToken = " ", user = User(roles = listOf(CLIENT_ROLE))))
        })

        vm.eventFlow.test {
            sessionReady.complete(Unit)

            assertEquals(RolesEvent.SessionUnavailable, awaitItem())
            expectNoEvents()
        }
        assertTrue(vm.uiState.first().isLoading)
    }

    @Test
    fun `click en rol cliente navega al grafo de cliente`() = runTest {
        val vm = createViewModel(validSession())

        vm.eventFlow.test {
            vm.onRoleClick(CLIENT_ROLE)

            assertEquals(RolesEvent.NavigateToRole(AppGraph.Client), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `click en rol admin navega al grafo de admin`() = runTest {
        val vm = createViewModel(validSession())

        vm.eventFlow.test {
            vm.onRoleClick(Rol(name = "ADMIN", route = AppRoutes.ADMIN))

            assertEquals(RolesEvent.NavigateToRole(AppGraph.Admin), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `ruta desconocida muestra error y no navega`() = runTest {
        val vm = createViewModel(validSession())

        vm.eventFlow.test {
            vm.onRoleClick(Rol(name = "OTRO", route = "client"))

            assertEquals(
                RolesEvent.ShowErrorRes(R.string.str_unknown_role),
                awaitItem()
            )
            expectNoEvents()
        }
    }

    @Test
    fun `ruta vacia muestra error y no navega`() = runTest {
        val vm = createViewModel(validSession())

        vm.eventFlow.test {
            vm.onRoleClick(Rol(name = "SIN RUTA"))

            assertEquals(
                RolesEvent.ShowErrorRes(R.string.str_unknown_role),
                awaitItem()
            )
            expectNoEvents()
        }
    }

    @Test
    fun `clicks repetidos solo emiten una navegacion`() = runTest {
        val vm = createViewModel(validSession())

        vm.eventFlow.test {
            vm.onRoleClick(CLIENT_ROLE)
            vm.onRoleClick(CLIENT_ROLE)

            assertEquals(RolesEvent.NavigateToRole(AppGraph.Client), awaitItem())
            expectNoEvents()
        }
    }

    private fun createViewModel(session: AuthResponse?): RolesViewModel =
        createViewModel(session?.let(::flowOf) ?: emptyFlow())

    private fun createViewModel(sessionFlow: Flow<AuthResponse>): RolesViewModel {
        val repository = FakeAuthRepository(sessionFlow)
        val authUseCase = AuthUseCase(
            login = LoginUseCase(repository),
            register = RegisterUseCase(repository),
            saveSession = SaveSessionUseCase(repository),
            updateSession = UpdateSessionUseCase(repository),
            logout = LogoutUseCase(repository),
            getSessionData = GetSessionDataUseCase(repository)
        )
        return RolesViewModel(authUseCase)
    }

    private fun validSession() = AuthResponse(
        accessToken = "token",
        user = User(roles = listOf(CLIENT_ROLE))
    )

    private companion object {
        val CLIENT_ROLE = Rol(id = "1", name = "CLIENT", route = AppRoutes.CLIENT)
    }

    private class FakeAuthRepository(
        private val sessionFlow: Flow<AuthResponse>
    ) : AuthRepository {

        override fun getSessionData(): Flow<AuthResponse> = sessionFlow

        override suspend fun login(email: String, password: String): Resource<AuthResponse> =
            TODO("No se usa en RolesViewModelTest")

        override suspend fun register(user: User): Resource<AuthResponse> =
            TODO("No se usa en RolesViewModelTest")

        override suspend fun saveSession(authResponse: AuthResponse) =
            TODO("No se usa en RolesViewModelTest")

        override suspend fun logout() =
            TODO("No se usa en RolesViewModelTest")

        override suspend fun updateSession(user: User) =
            TODO("No se usa en RolesViewModelTest")
    }
}
