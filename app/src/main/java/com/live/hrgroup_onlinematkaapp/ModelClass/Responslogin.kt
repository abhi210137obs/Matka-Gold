package com.live.hrgroup_onlinematkaapp.ModelClass


import com.google.gson.annotations.SerializedName

data class Responslogin(
    @SerializedName("success")
    val success: Boolean,

    @SerializedName("data")
    val data: UserData,

    @SerializedName("msg")
    val msg: String
) {
    data class UserData(
        @SerializedName("name")
        val name: String,

        @SerializedName("id")
        val id: Int,

        @SerializedName("contact")
        val contact: String,

        @SerializedName("type")
        val type: Int,

        @SerializedName("image")
        val image: String
    )
}
