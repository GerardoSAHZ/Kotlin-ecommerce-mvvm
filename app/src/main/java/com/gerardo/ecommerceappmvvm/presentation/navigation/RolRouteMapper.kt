package com.gerardo.ecommerceappmvvm.presentation.navigation

import com.gerardo.ecommerceappmvvm.domain.model.Rol

/** Convierte la ruta que viene del backend en un destino tipado del grafo de navegación. */
fun Rol.toAppGraphOrNull(): AppGraph? = when (route.trim()) {
    AppRoutes.CLIENT -> AppGraph.Client
    AppRoutes.ADMIN -> AppGraph.Admin
    else -> null
}
