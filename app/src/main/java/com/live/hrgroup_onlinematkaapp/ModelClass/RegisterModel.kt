package com.live.hrgroup_onlinematkaapp.ModelClass

import com.google.gson.annotations.SerializedName

data class RegisterModel(
    @SerializedName("message")
    val message: String,
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("users")
    val users: Users
) {
    data class Users(
        @SerializedName("contact")
        val contact: String,
        @SerializedName("id")
        val id: Int,
        @SerializedName("image")
        val image: String,
        @SerializedName("name")
        val name: String,
        @SerializedName("status")
        val status: Int
    )
}




//data class RegisterModel (
//        val message: String,
//        val success: Boolean,
//        val users: List<Users>
//
//){ data class Users(
//    val contact: String,
//    val id: Int,
//    val image: String,
//    val name: String,
//    val status: Int
//)}
