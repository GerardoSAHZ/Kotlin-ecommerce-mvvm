package com.gerardo.ecommerceappmvvm.core

import com.gerardo.ecommerceappmvvm.BuildConfig

object Config {
    // URL del backend: no está hardcodeada en el código, viene de la propiedad
    // APP_BASE_URL de gradle.properties a través de BuildConfig.
    const val BASE_URL = BuildConfig.BASE_URL
    const val AUTH_PREFERENCE = "AUTH_PREF"
    const val AUTH_KEY = "AUTH_KEY"
}
