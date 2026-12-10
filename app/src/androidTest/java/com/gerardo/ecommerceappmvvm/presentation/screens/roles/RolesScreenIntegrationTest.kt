package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.gerardo.ecommerceappmvvm.HiltTestActivity
import com.gerardo.ecommerceappmvvm.R
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.Rol
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppGraph
import com.gerardo.ecommerceappmvvm.presentation.navigation.AppRoutes
import com.gerardo.ecommerceappmvvm.ui.theme.KotlinEcommerceMVVMTheme
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

/**
 * Integración real de presentation.screens.roles:
 * Hilt -> AuthRepository (fake en memoria) -> AuthUseCase -> RolesViewModel -> RolesScreen.
 * La navegación se captura en los lambdas para no depender del NavController global.
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class RolesScreenIntegrationTest {
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<HiltTestActivity>()

    @Inject
    lateinit var fakeAuthRepository: FakeAuthRepository

    @Before
    fun setUp() {
        hiltRule.inject()
        fakeAuthRepository.reset()
        runBlocking { fakeAuthRepository.saveSession(validSession()) }
    }

    @After
    fun tearDown() {
        fakeAuthRepository.reset()
    }

    @Test
    fun givenLoadingWhenScreenLoadsThenShowsLoadingAndNoRoleContent() {
        setRolesScreen()

        // El gate del fake mantiene la lectura de sesión pendiente: la UI debe estar cargando.
        composeRule.waitForIdle()
        composeRule.onNodeWithTag(RolesTestTags.LOADING).assertIsDisplayed()
        composeRule.onNodeWithTag(RolesTestTags.EMPTY).assertIsNotDisplayed()
        composeRule.onNodeWithText("CLIENT").assertIsNotDisplayed()
        composeRule.onNodeWithText(string(R.string.str_session_error_title)).assertIsNotDisplayed()

        releaseSessionAndWait() // Sincroniza el test con Compose:

        composeRule.onNodeWithTag(RolesTestTags.LOADING).assertIsNotDisplayed()
        composeRule.onNodeWithText("CLIENT").assertIsDisplayed()
    }

    @Test
    fun givenSavedSessionWhenScreenLoadsThenShowsRolesAndNavigatesToClient() {
        var destination: AppGraph? = null

        setRolesScreen(onNavigateToRole = { destination = it })
        releaseSessionAndWait()

        composeRule.onNodeWithText(string(R.string.str_select_role_title)).assertIsDisplayed()
        composeRule.onNodeWithText("CLIENT").assertIsDisplayed()
        composeRule.onNodeWithText("ADMIN").assertIsDisplayed()
        composeRule.onNodeWithTag(RolesTestTags.EMPTY).assertIsNotDisplayed()
        composeRule.onNodeWithText(string(R.string.str_no_roles)).assertIsNotDisplayed()

        composeRule.onNodeWithTag(RolesTestTags.roleItem(CLIENT_ROLE.id)).performClick()
        composeRule.waitForIdle()

        assertEquals(AppGraph.Client, destination)
    }

    @Test
    fun givenAdminRoleWhenClickedThenNavigatesToAdminGraph() {
        var destination: AppGraph? = null

        setRolesScreen(onNavigateToRole = { destination = it })
        releaseSessionAndWait()

        composeRule.onNodeWithTag(RolesTestTags.roleItem(ADMIN_ROLE.id)).performClick()
        composeRule.waitForIdle()

        assertEquals(AppGraph.Admin, destination)
    }

    @Test
    fun givenRepeatedRoleClickThenNavigatesOnlyOnce() {
        var destination: AppGraph? = null
        var navigationCount = 0

        setRolesScreen(
            onNavigateToRole = {
                destination = it
                navigationCount++
            },
        )
        releaseSessionAndWait()

        val clientItem = composeRule.onNodeWithTag(RolesTestTags.roleItem(CLIENT_ROLE.id))
        clientItem.performClick()
        clientItem.performClick()
        composeRule.waitForIdle()

        assertEquals(AppGraph.Client, destination)
        assertEquals(1, navigationCount)
    }

    @Test
    fun givenEmptyRolesWhenScreenLoadsThenShowsEmptyMessage() {
        runBlocking { fakeAuthRepository.saveSession(sessionWithRoles(emptyList())) }

        setRolesScreen()
        releaseSessionAndWait()

        composeRule.onNodeWithTag(RolesTestTags.EMPTY).assertIsDisplayed()
        composeRule.onNodeWithText(string(R.string.str_no_roles)).assertIsDisplayed()
        composeRule.onNodeWithTag(RolesTestTags.LOADING).assertIsNotDisplayed()
        composeRule.onNodeWithText("CLIENT").assertIsNotDisplayed()
        composeRule.onNodeWithText("ADMIN").assertIsNotDisplayed()
    }

    @Test
    fun givenUnknownRoleWhenClickedThenShowsSnackbarAndDoesNotNavigate() {
        var destination: AppGraph? = null
        runBlocking { fakeAuthRepository.saveSession(sessionWithRoles(listOf(UNKNOWN_ROLE))) }

        setRolesScreen(onNavigateToRole = { destination = it })
        releaseSessionAndWait()

        composeRule.onNodeWithText(UNKNOWN_ROLE.name).assertIsDisplayed()
        composeRule.onNodeWithTag(RolesTestTags.roleItem(UNKNOWN_ROLE.id)).performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithText(string(R.string.str_unknown_role)).assertIsDisplayed()
        assertEquals(null, destination)
    }

    @Test
    fun givenNoSessionWhenScreenLoadsThenShowsDialogAndNavigatesToAuthOnlyOnAccept() {
        runBlocking { fakeAuthRepository.logout() }
        var navigatedToAuth = false

        setRolesScreen(onNavigateToAuth = { navigatedToAuth = true })
        releaseSessionAndWait()

        composeRule.onNodeWithText(string(R.string.str_session_error_title)).assertIsDisplayed()
        assertFalse(navigatedToAuth)

        // Back no debe cerrar el diálogo porque la sesión es obligatoria.
        composeRule.activity.onBackPressedDispatcher.onBackPressed()
        composeRule.waitForIdle()
        composeRule.onNodeWithText(string(R.string.str_session_error_title)).assertIsDisplayed()
        assertFalse(navigatedToAuth)

        composeRule.onNodeWithText(string(R.string.str_accept)).performClick()
        composeRule.waitForIdle()

        assertTrue(navigatedToAuth)
    }

    @Test
    fun givenSessionDialogShownWhenStateIsRestoredThenDialogRemainsAndAcceptNavigates() {
        runBlocking { fakeAuthRepository.logout() }
        var navigatedToAuth = false
        val restorationTester = StateRestorationTester(composeRule)

        restorationTester.setContent {
            KotlinEcommerceMVVMTheme {
                RolesScreen(
                    onNavigateToRole = {},
                    onNavigateToAuth = { navigatedToAuth = true },
                )
            }
        }

        releaseSessionAndWait()
        composeRule.onNodeWithText(string(R.string.str_session_error_title)).assertIsDisplayed()
        assertFalse(navigatedToAuth)

        // El evento SessionUnavailable no se reemite: el diálogo debe sobrevivir al guardado.
        restorationTester.emulateSavedInstanceStateRestore()
        composeRule.waitForIdle()

        composeRule.onNodeWithText(string(R.string.str_session_error_title)).assertIsDisplayed()
        assertFalse(navigatedToAuth)

        composeRule.onNodeWithText(string(R.string.str_accept)).performClick()
        composeRule.waitForIdle()

        assertTrue(navigatedToAuth)
    }

    private fun setRolesScreen(
        onNavigateToRole: (AppGraph) -> Unit = {},
        onNavigateToAuth: () -> Unit = {},
    ) {
        composeRule.setContent {
            KotlinEcommerceMVVMTheme {
                RolesScreen(
                    onNavigateToRole = onNavigateToRole,
                    onNavigateToAuth = onNavigateToAuth,
                )
            }
        }
    }

    private fun releaseSessionAndWait() {
        composeRule.waitForIdle() // Deja que ObserveAsEvents empiece a recolectar.
        fakeAuthRepository.releaseSessionRead() // Abre el gate de lectura de sesión.
        composeRule.waitForIdle() // Espera la recomposición con el resultado.
    }

    private fun string(resId: Int): String = composeRule.activity.getString(resId)

    private fun sessionWithRoles(roles: List<Rol>) =
        AuthResponse(
            accessToken = "Bearer test-access-token",
            refreshToken = "test-refresh-token",
            user =
                User(
                    id = "1",
                    name = "Test User",
                    roles = roles,
                ),
        )

    private fun validSession() = sessionWithRoles(listOf(CLIENT_ROLE, ADMIN_ROLE))

    private companion object {
        val CLIENT_ROLE = Rol(id = "1", name = "CLIENT", route = AppRoutes.CLIENT)
        val ADMIN_ROLE = Rol(id = "2", name = "ADMIN", route = AppRoutes.ADMIN)
        val UNKNOWN_ROLE = Rol(id = "3", name = "OTRO", route = "unknown")
    }
}
