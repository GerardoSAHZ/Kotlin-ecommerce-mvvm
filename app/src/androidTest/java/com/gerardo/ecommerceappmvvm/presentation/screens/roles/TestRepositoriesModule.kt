package com.gerardo.ecommerceappmvvm.presentation.screens.roles

import com.gerardo.ecommerceappmvvm.di.RepositoryModule
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.Category
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.gerardo.ecommerceappmvvm.domain.repository.AuthRepository
import com.gerardo.ecommerceappmvvm.domain.repository.CategoriesRepository
import com.gerardo.ecommerceappmvvm.domain.repository.UsersRepository
import com.gerardo.ecommerceappmvvm.domain.util.Resource
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import java.io.File
import javax.inject.Singleton

/**
 * Sustituye a RepositoryModule en tests. Evita DataStore/red: la sesiÃ³n se
 * mantiene en memoria y se controla desde RolesScreenIntegrationTest.
 * Este archivo reemplaza tus repositorios reales de producciÃ³n (DataStore, Retrofit, Room, etc.)
 * por implementaciones fake en memoria para que los tests instrumentados con Hilt corran rÃ¡pido,
 * sin red y de forma determinista.
 */
@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RepositoryModule::class],
)
object TestRepositoriesModule {
    @Provides
    @Singleton
    fun provideFakeAuthRepository(): FakeAuthRepository = FakeAuthRepository()

    @Provides
    @Singleton
    fun provideAuthRepository(fake: FakeAuthRepository): AuthRepository =
        // Expone la misma instancia fake como AuthRepository para los casos de uso.
        fake

    @Provides
    @Singleton
    fun provideUsersRepository(): UsersRepository = FakeUsersRepository()

    @Provides
    @Singleton
    fun provideCategoriesRepository(): CategoriesRepository = FakeCategoriesRepository()
}

class FakeAuthRepository : AuthRepository {
    private val session = MutableStateFlow(AuthResponse())
    private var sessionReadGate = CompletableDeferred<Unit>() // pausa manual

    /** Deja que el test decida cuÃ¡ndo se lee la sesiÃ³n, cuando ObserveAsEvents ya estÃ¡ activo. */
    fun releaseSessionRead() { // pausa controlada por el test
        sessionReadGate.complete(Unit) // abre la puerta y dejas que avance la lectura de session suspendida
    }

    fun reset() {
        session.value = AuthResponse()
        sessionReadGate = CompletableDeferred<Unit>()
    }

    override fun getSessionData(): Flow<AuthResponse> =
        flow {
            sessionReadGate.await() //
            emit(session.value)
        }

    override suspend fun saveSession(authResponse: AuthResponse) {
        session.value = authResponse
    }

    override suspend fun logout() {
        session.value = AuthResponse()
    }

    override suspend fun updateSession(user: User) {
        session.value = session.value.copy(user = user)
    }

    override suspend fun login(
        email: String,
        password: String,
    ): Resource<AuthResponse> = Resource.Success(session.value)

    override suspend fun register(user: User): Resource<AuthResponse> = Resource.Success(AuthResponse(user = user))
}

private class FakeUsersRepository : UsersRepository {
    override suspend fun update(
        id: String,
        user: User,
    ): Resource<User> = Resource.Success(user)

    override suspend fun updatewithImage(
        id: String,
        user: User,
        file: File,
    ): Resource<User> = Resource.Success(user)
}

private class FakeCategoriesRepository : CategoriesRepository {
    override suspend fun create(
        category: Category,
        file: File?,
    ): Resource<Category> = Resource.Success(category)

    override fun getCategories(): Flow<Resource<List<Category>>> = flowOf(Resource.Success(emptyList()))

    override suspend fun update(
        id: String,
        category: Category,
    ): Resource<Category> = Resource.Success(category)

    override suspend fun updateWithImage(
        id: String,
        category: Category,
        file: File?,
    ): Resource<Category> = Resource.Success(category)

    override suspend fun delete(id: String): Resource<Unit> = Resource.Success(Unit)
}
