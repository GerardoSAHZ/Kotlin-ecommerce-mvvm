package com.gerardo.ecommerceappmvvm.domain.model

import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

data class User(
    @SerializedName("id")val id: String? = null,
    @SerializedName("name")val name: String = "",
    @SerializedName("lastname")val lastname: String = "",
    @SerializedName("email")val email: String? = null,
    @SerializedName("phone")val phone: String = "",
    @SerializedName("password")val password: String? = null,
    @SerializedName("image")val image: String? = null,
    @SerializedName("notification_token")val notificationToken: String? = null,
    @SerializedName("roless")val roles: List<Rol>? = null
){
    fun toJson(): String = Gson().toJson(User(
        id,
        name,
        lastname,
        email,
        phone,
        password,
        if (!image.isNullOrBlank()) URLEncoder.encode(image, StandardCharsets.UTF_8.toString()) else "",
        notificationToken,
        roles?.map { rol -> Rol.fromJson(rol.toJson()) }
    )) // regresara un string de la clase User en formato json

    companion object { //fun static Significa que puedes llamar a las funciones dentro de este objeto sin tener que crear una instancia de la clase. Tienes que instanciar Gson() en cada lugar donde lo uses si no se usa el companion.
        fun fromJson(data: String): User = Gson().fromJson(data, User::class.java)
    }
}
