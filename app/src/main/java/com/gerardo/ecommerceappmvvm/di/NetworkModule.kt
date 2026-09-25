package com.gerardo.ecommerceappmvvm.di

import com.gerardo.ecommerceappmvvm.core.Config
import com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore.AuthDataStore
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.AuthService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.UsersService
import com.gerardo.ecommerceappmvvm.data.dataSource.remote.service.CategoriesService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


@Module //esta anotacion le dice a hilt es el lugar donde defines cómo se crean los objetos (manul de instrucciones) que Hilt no puede instanciar por sí solo (interfaces o librerías externas).
@InstallIn(SingletonComponent::class) // garantiza que esas dependencias estén disponibles globalmente en cualquier parte de tu app y que no se destruyan hasta que la app se cierre.
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(datastore: AuthDataStore): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val token = runBlocking {
                    datastore.getData().first().token
                }
                val newRequest = chain.request().newBuilder()
                    .apply {
                        if(!token.isNullOrBlank()){
                            addHeader("Authorization", token)
                        }
                    }
                    .build()
                chain.proceed(newRequest)
            }
            // 1. Tiempo máximo para establecer la conexión con el servidor
            .connectTimeout(30, TimeUnit.SECONDS)
            // 2. Tiempo máximo de espera entre dos paquetes de datos que envía el servidor
            .readTimeout(30, TimeUnit.SECONDS)
            // 3. Tiempo máximo para enviarle datos al servidor (ej. subir fotos/datos)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides // le dice a Hilt cómo crear una instancia de Retrofit. Aquí le dices: "Hilt, cuando alguien te pida un 'Retrofit', ejecuta ESTE código"
    @Singleton //define el alcance (scope), garantizando que ese objeto sea único y global para toda tu aplicación Android.
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit
            .Builder()
            .baseUrl(Config.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()) // cuando recibes información, transforma el JSON > Objeto Kotlin, y cuando envías información (como un formulario de registro), transforma el Objeto Kotlin >️ JSON.
            .build()
    }


    @Provides
    @Singleton
    fun provideAuthService(retrofit: Retrofit): AuthService {
        return retrofit.create(AuthService::class.java)
    }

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
}


/*
Al usar SingletonComponent::class, le estás diciendo a Hilt:
"Todos los objetos que se creen dentro de este módulo van a vivir durante toda la vida de la aplicación (desde que el usuario abre la app hasta que la cierra por completo)."
 */