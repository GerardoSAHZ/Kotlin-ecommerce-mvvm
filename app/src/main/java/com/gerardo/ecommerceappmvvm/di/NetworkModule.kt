package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.core.Config
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.AuthInterceptor
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.TokenAuthenticator
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.AuthService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.CategoriesService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.UsersService
import com.google.gson.FieldNamingPolicy
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.TimeUnit
import javax.inject.Qualifier
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthOkHttpClient

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainOkHttpClient

// Modulo de Hilt: define como crear dependencias que Hilt no puede instanciar solo.
@Module
@InstallIn(
    SingletonComponent::class
) // garantiza que esas dependencias estÃ©n disponibles globalmente en cualquier parte de tu app y que no se destruyan hasta que la app se cierre.
object NetworkModule {
    // 0. Interceptor global para ver requests y responses en Logcat
    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    // 1. OkHttpClient limpio exclusivo para autenticaciÃ³n/refresco (sin interceptores)
    @Provides
    @Singleton
    @AuthOkHttpClient
    fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // 2. Retrofit dedicado Ãºnicamente a AuthService usando el cliente limpio
    @Provides
    @Singleton
    fun provideAuthService(@AuthOkHttpClient okHttpClient: OkHttpClient): AuthService {
        return Retrofit.Builder()
            .baseUrl(Config.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthService::class.java)
    }

    // 3. OkHttpClient principal para peticiones autenticadas (incluye Interceptor y Authenticator)
    @Provides
    @Singleton
    @MainOkHttpClient
    fun provideMainOkHttpClient(
        authInterceptor: AuthInterceptor,
        tokenAuthenticator: TokenAuthenticator,
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .authenticator(tokenAuthenticator)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // 4. Retrofit principal consumido por los servicios de la app.
    // Le dice a Hilt cÃ³mo crear un Retrofit: cuando alguien lo pida, ejecuta este cÃ³digo.
    // @Singleton garantiza que la instancia sea Ãºnica y global para toda la app.
    @Provides
    @Singleton
    fun provideRetrofit(@MainOkHttpClient okHttpClient: OkHttpClient): Retrofit {
        return Retrofit
            .Builder()
            .baseUrl(Config.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(
                GsonConverterFactory.create()
            ) // cuando recibes informaciÃ³n, transforma el JSON > Objeto Kotlin, y cuando envÃ­as informaciÃ³n (como un formulario de registro), transforma el Objeto Kotlin >ï¸ JSON.
            .build()
    }

    /*@Provides
    @Singleton
    fun provideAuthService(retrofit: Retrofit): AuthService {
        return retrofit.create(AuthService::class.java)
    }*/

    @Provides
    @Singleton
    fun provideUsersService(retrofit: Retrofit): UsersService {
        return retrofit.create(UsersService::class.java)
    }

    @Provides
    @Singleton
    fun provideCategoriesService(retrofit: Retrofit): CategoriesService {
        return retrofit.create(CategoriesService::class.java)
    }

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder()
            .setLenient() // Permite JSONs ligeramente malformados o no estrictos
            .setFieldNamingPolicy(
                FieldNamingPolicy.IDENTITY
            ) // Mantiene los nombres tal cual estÃ¡n en la data class o respeta @SerializedName
            .serializeNulls() // Opcional: incluye campos explÃ­citamente nulos si tu API lo requiere
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'") // Mapeo automÃ¡tico de timestamps ISO-8601
            .create()
    }
}

/*
Al usar SingletonComponent::class, le estÃ¡s diciendo a Hilt:
"Todos los objetos que se creen dentro de este mÃ³dulo van a vivir durante toda la vida de la aplicaciÃ³n (desde que el usuario abre la app hasta que la cierra por completo)."
 */
