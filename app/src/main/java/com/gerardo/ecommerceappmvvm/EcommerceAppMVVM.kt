package com.gerardo.ecommerceappmvvm

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp // inicializa Hilt
class EcommerceAppMVVM : Application()

// Inicializar el contenedor de dependencias de Hilt a nivel de aplicación.
