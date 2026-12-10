package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import app.cash.turbine.test
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.AuthUseCase
import com.gerardo.ecommerceappmvvm.domain.useCase.auth.GetSessionDataUseCase
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppRoutes
import com.gerardo.ecommerceappmvvm.util.MainDispatcherRule
import com.google.common.truth.Truth.assertThat
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.io.IOException

class RolesViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    // Mock del caso de uso de autenticaciÃ³n: el VM solo consume getSessionData()
    private val getSessionDataUseCase = mockk<GetSessionDataUseCase>() // invocar el caso de uso getSessionDataUseCase
    private val authUseCase = mockk<AuthUseCase>() // getSessionDataUseCase devuelve Flow<AuthResponse>

    @After
    fun tearDown() = clearAllMocks()

    @Test
    fun `given valid session when viewmodel initializes then loads roles and disables loading`() =
        runTest {
            // Given
            val roles =
                listOf(
                    CLIENT_ROLE,
                    ADMIN_ROLE,
                )
            val authResponse = validSession(roles)

            // When
            val vm = createViewModel(authResponse)
            advanceUntilIdle()

            // Then
            val state = vm.uiState.first()
            assertThat(state.roles).containsExactlyElementsIn(roles).inOrder()
            assertThat(state.isLoading).isFalse()
            verify(exactly = 1) { authUseCase.getSessionData }
            vm.eventFlow.test { expectNoEvents() }
        }

    @Test
    fun `given no session when viewmodel initializes then emits session unavailable and keeps loading`() =
        runTest {
            // Given
            val sessionReady = CompletableDeferred<Unit>() // sessionReady actÃºa como una "pausa manual" para el flujo simulado
            // When
            val vm =
                createViewModel(
                    flow {
                        sessionReady.await()
                    },
                ) // emulamos el flujo que devuelve getSessionDataUseCase//sessionReady.await() (como si el repositorio aÃºn no hubiera terminado de responder).queda pausado indefinidamente hasta que tu test desbloquee sessionReady
            vm.eventFlow.test { // inicia una sesion de prueba para el flujo de eventos
                sessionReady.complete(Unit) // continua la ejecuciÃ³n del flujo simulado
                // Then
                assertEquals(RolesEvent.SessionUnavailable, awaitItem())
                expectNoEvents() // Verifica que, tras emitir SessionUnavailable, no se emita ningÃºn otro evento adicional dentro de la prueba.
            }
            assertTrue(vm.uiState.first().isLoading)
        }

    @Test
    fun `given blank token when viewmodel initializes then emits session unavailable`() =
        runTest {
            // Given
            val sessionReady = CompletableDeferred<Unit>()
            val vm =
                createViewModel(
                    flow {
                        sessionReady.await()
                        emit(AuthResponse(accessToken = " ", user = User(roles = listOf(CLIENT_ROLE))))
                    },
                )
            // When
            vm.eventFlow.test { // inicia una sesion de prueba para el flujo de eventos
                sessionReady.complete(Unit) // continua la ejecuciÃ³n del flujo simulado
                // Then
                assertEquals(RolesEvent.SessionUnavailable, awaitItem())
                expectNoEvents()
            }
            assertTrue(vm.uiState.first().isLoading)
        }

    @Test
    fun `given session read error when viewmodel initializes then emits session unavailable and keeps loading`() =
        runTest {
            val sessionReady = CompletableDeferred<Unit>()
            val vm =
                createViewModel(
                    flow<AuthResponse> {
                        sessionReady.await()
                        throw IOException()
                    },
                )

            vm.eventFlow.test {
                sessionReady.complete(Unit)
                assertEquals(RolesEvent.SessionUnavailable, awaitItem())
            }
            assertTrue(vm.uiState.first().isLoading)
        }

    @Test
    fun `given null token when viewmodel initializes then emits session unavailable and keeps loading`() =
        runTest {
            val sessionReady = CompletableDeferred<Unit>()
            val vm =
                createViewModel(
                    flow<AuthResponse> {
                        sessionReady.await()
                        emit(AuthResponse(accessToken = null, user = User(roles = listOf(CLIENT_ROLE))))
                    },
                )

            vm.eventFlow.test {
                sessionReady.complete(Unit)
                assertEquals(RolesEvent.SessionUnavailable, awaitItem())
            }
            assertTrue(vm.uiState.first().isLoading)
        }

    @Test
    fun `given session without user when viewmodel initializes then loads empty roles and disables loading`() =
        runTest {
            val vm = createViewModel(AuthResponse(accessToken = "token", user = null))

            val state = vm.uiState.first()
            assertThat(state.roles).isEmpty()
            assertThat(state.isLoading).isFalse()
        }

    @Test
    fun `given session with null roles when viewmodel initializes then loads empty roles and disables loading`() =
        runTest {
            val vm =
                createViewModel(
                    AuthResponse(accessToken = "token", user = User(roles = null)),
                )

            val state = vm.uiState.first()
            assertThat(state.roles).isEmpty()
            assertThat(state.isLoading).isFalse()
        }

    @Test
    fun `given client rol when role clicked then navigate to client graph`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(CLIENT_ROLE)

                assertEquals(RolesEvent.NavigateToRole(AppGraph.Client), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `given admin rol when role clicked then navigate to admin graph`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(ADMIN_ROLE)

                assertEquals(RolesEvent.NavigateToRole(AppGraph.Admin), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `given route with spaces when role clicked then navigates to client graph`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(Rol(route = "  ${AppRoutes.CLIENT}  "))

                assertEquals(RolesEvent.NavigateToRole(AppGraph.Client), awaitItem())
                cancelAndIgnoreRemainingEvents() // cancela la prueba y no espera mÃ¡s eventos
            }
        }

    @Test
    fun `given repeated unknown role when clicked then emits error each time`() =
        runTest {
            val vm = createViewModel(validSession())
            val unknownRole = Rol(name = "OTRO", route = "unknown")

            vm.eventFlow.test {
                vm.onRoleClick(unknownRole)
                vm.onRoleClick(unknownRole)

                assertEquals(RolesEvent.ShowErrorRes(R.string.str_unknown_role), awaitItem())
                assertEquals(RolesEvent.ShowErrorRes(R.string.str_unknown_role), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `given unknown then valid role when clicked then navigates after error`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(Rol(name = "OTRO", route = "unknown"))
                assertEquals(RolesEvent.ShowErrorRes(R.string.str_unknown_role), awaitItem())

                vm.onRoleClick(CLIENT_ROLE)
                assertEquals(RolesEvent.NavigateToRole(AppGraph.Client), awaitItem())
                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `given unknown role when role clicked then shows error and doesn't navigate`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(Rol(name = "OTRO", route = "client"))

                assertEquals(
                    RolesEvent.ShowErrorRes(R.string.str_unknown_role),
                    awaitItem(),
                )
                expectNoEvents()
            }
        }

    @Test
    fun `given empty route when role clicked then emits unknown role and doesn't navigate`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(Rol(name = "SIN RUTA"))

                assertEquals(
                    RolesEvent.ShowErrorRes(R.string.str_unknown_role),
                    awaitItem(),
                )
                expectNoEvents()
            }
        }

    @Test
    fun `given valid role when role clicked repeatedly then emits only one navigation`() =
        runTest {
            val vm = createViewModel(validSession())

            vm.eventFlow.test {
                vm.onRoleClick(CLIENT_ROLE)
                vm.onRoleClick(CLIENT_ROLE)

                assertEquals(RolesEvent.NavigateToRole(AppGraph.Client), awaitItem())
                expectNoEvents()
            }
        }

    private fun createViewModel(session: AuthResponse?): RolesViewModel =
        createViewModel(
            session?.let(::flowOf) ?: emptyFlow(),
        ) // si session es null devuelve un flow vacio y si no es null devuelve un flow con el valor de session

    private fun createViewModel(sessionFlow: Flow<AuthResponse>): RolesViewModel {
        every { authUseCase.getSessionData } returns getSessionDataUseCase // emulamos el caso de uso getSessionDataUseCase
        every { getSessionDataUseCase() } returns sessionFlow // emulamos el flow que devuelve getSessionDataUseCase
        return RolesViewModel(authUseCase) // retornamos el ViewModel con el caso de uso authUseCase
    }

    private fun validSession(roles: List<Rol> = listOf(CLIENT_ROLE)) =
        AuthResponse(
            accessToken = "token",
            user = User(roles = roles),
        )

    private companion object {
        val CLIENT_ROLE = Rol(id = "1", name = "CLIENT", route = AppRoutes.CLIENT)
        val ADMIN_ROLE = Rol(id = "2", name = "ADMIN", route = AppRoutes.ADMIN)
    }
}
