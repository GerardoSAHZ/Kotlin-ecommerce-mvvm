package com.gerardo.ecommerceappmvvm.domain.util

// Clase sellada que representa el estado de una operación (cargando, éxito o fallo).
sealed class Resource<out T> {

    // Estado único sin datos; singleton.
    object Loading : Resource<Nothing>()

    // Éxito: transporta el dato de salida de tipo T.
    data class Success<out T>(val data: T) : Resource<T>()

    // Fallo: transporta el mensaje de error.
    data class Failure<out T>(val message: String) : Resource<T>()
}

/*
 <out T>: Como vimos antes, este es el genérico "de salida".El out garantiza que este dato solo se va a leer (va a salir de la clase) y permite la flexibilidad de tipos (covarianza).
 */
