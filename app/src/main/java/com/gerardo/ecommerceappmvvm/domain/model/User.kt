package com.gerardo.ecommerceappmvvm.domain.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String = "",
    @SerializedName("lastname") val lastname: String = "",
    @SerializedName("email") val email: String? = null,
    @SerializedName("phone") val phone: String = "",
    @SerializedName("password") val password: String? = null,
    @SerializedName("image") val image: String? = null,
    @SerializedName("notification_token") val notificationToken: String? = null,
    @SerializedName("roless") val roles: List<Rol>? = null
)
