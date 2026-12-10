package com.gerardo.ecommerceappmvvm.domain.util

sealed class Resource<out T> { // /es una clase sellada de nombre result que saldran datos de tipo generico

    object Loading : Resource<Nothing>() // Un objeto único, no lleva datos, el padre no espera nada. Es un singleton. no se usa data class porque no lleva datos.

    data class Success<out T>(val data: T) : Resource<T>() // Es una clase de datos llamada Success, que transporta datos de salida genéricos de tipo T. Recibe ese dato genérico en su constructor primario mediante la propiedad data, hereda de la clase Result<T> y los paréntesis () indican que se ejecuta el constructor de esa clase padre para inicializar la herencia.

    data class Failure<out T>(val message: String) : Resource<T>() // es una clase sellada llaamda Failured que transporta datos de salida genericos y recibe excepciones (errores) en su constructor primario. y hereda de la clase Result<T> y los parentesis () indican que se ejecuta el constructor de esa clase padre para inicializar la herencia.
}

/*
 <out T>: Como vimos antes, este es el genérico "de salida".El out garantiza que este dato solo se va a leer (va a salir de la clase) y permite la flexibilidad de tipos (covarianza).
 */
