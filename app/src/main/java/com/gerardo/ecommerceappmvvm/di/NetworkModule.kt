package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.core.Config
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.AuthInterceptor
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.TokenAuthenticator
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.AuthService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.UsersService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.CategoriesService
import com.google.gson.FieldNamingPolicy
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Qualifier
import javax.inject.Singleton
import okhttp3.logging.HttpLoggingInterceptor


@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class AuthOkHttpClient

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainOkHttpClient

@Module //esta anotacion le dice a hilt es el lugar donde defines cómo se crean los objetos (manul de instrucciones) que Hilt no puede instanciar por sí solo (interfaces o librerías externas).
@InstallIn(SingletonComponent::class) // garantiza que esas dependencias estén disponibles globalmente en cualquier parte de tu app y que no se destruyan hasta que la app se cierre.
object NetworkModule {

    // 0. Interceptor global para ver requests y responses en Logcat
    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    // 1. OkHttpClient limpio exclusivo para autenticación/refresco (sin interceptores)
    @Provides
    @Singleton
    @AuthOkHttpClient
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // 2. Retrofit dedicado únicamente a AuthService usando el cliente limpio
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

    // 4. Retrofit principal consumido por los servicios de la app
    @Provides // le dice a Hilt cómo crear una instancia de Retrofit. Aquí le dices: "Hilt, cuando alguien te pida un 'Retrofit', ejecuta ESTE código"
    @Singleton //define el alcance (scope), garantizando que ese objeto sea único y global para toda tu aplicación Android.
    fun provideRetrofit(@MainOkHttpClient okHttpClient: OkHttpClient): Retrofit {
        return Retrofit
            .Builder()
            .baseUrl(Config.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()) // cuando recibes información, transforma el JSON > Objeto Kotlin, y cuando envías información (como un formulario de registro), transforma el Objeto Kotlin >️ JSON.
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
            .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY) // Mantiene los nombres tal cual están en la data class o respeta @SerializedName
            .serializeNulls() // Opcional: incluye campos explícitamente nulos si tu API lo requiere
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'") // Mapeo automático de timestamps ISO-8601
            .create()
    }
}


/*
Al usar SingletonComponent::class, le estás diciendo a Hilt:
"Todos los objetos que se creen dentro de este módulo van a vivir durante toda la vida de la aplicación (desde que el usuario abre la app hasta que la cierra por completo)."
 */