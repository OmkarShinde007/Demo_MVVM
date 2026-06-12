package com.omkar.demo_mvvm.data.remote.dto

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class UserDTO(
    @SerializedName("id")
    val id : Int,
    val name : String,
    val username : String,
    val address : Address
)

data class Address(
    val street : String,
    val zipcode : String
)
