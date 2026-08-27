package com.gerardo.ecommerceappmvvm.domain.model

import com.google.gson.Gson
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

data class Rol(
    val id: String,
    val name: String,
    val image: String,
    val route: String
){
    fun toJson(): String = Gson().toJson(Rol(
        id,
        name,
        if (!image.isNullOrBlank()) URLEncoder.encode(image, StandardCharsets.UTF_8.toString()) else "",
        route
    ))

    companion object { //fun static Significa que puedes llamar a las funciones dentro de este objeto sin tener que crear una instancia de la clase. Tienes que instanciar Gson() en cada lugar donde lo uses si no se usa el companion.
        fun fromJson(data: String): Rol = Gson().fromJson(data, Rol::class.java)
    }
}
