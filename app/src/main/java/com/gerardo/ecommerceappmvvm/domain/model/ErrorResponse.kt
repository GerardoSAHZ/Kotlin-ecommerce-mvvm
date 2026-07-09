package com.gerardo.ecommerceappmvvm.domain.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true) //nos ayuda
data class ErrorResponse(
    val statusCode: Int  = 500,
    val message: String = ""
)
