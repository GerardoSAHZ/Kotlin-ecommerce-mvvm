package com.gerardo.ecommerceappmvvm.domain.model

import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable


@Serializable
data class Category(

    @SerializedName("id")
    val id: String? = null,

    @SerializedName("name")
    val name: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("image")
    val image: String? = null

) {

    /*fun toJson(): String = Gson().toJson(Category(
        id,
        name,
        description,
        //if (!image.isNullOrBlank()) URLEncoder.encode(image, StandardCharsets.UTF_8.toString()) else ""
        image
    ))

    companion object{
        fun fromJson(data: String): Category = Gson().fromJson(data, Category::class.java)
    }*/

}
