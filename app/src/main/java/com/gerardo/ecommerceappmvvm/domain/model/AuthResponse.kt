package com.gerardo.ecommerceappmvvm.domain.model

import com.google.gson.Gson

data class AuthResponse(
    val user: User? = null,
    val accessToken: String? = null,
    val refreshToken: String? = null
){
    /*fun toJson(): String = Gson().toJson(this) //cadena de texto con formato json

    companion object{


        fun fromJson(data: String): AuthResponse = Gson().fromJson(data, AuthResponse::class.java) // conviertea de json a objeto AuthResponse
    }*/
}
