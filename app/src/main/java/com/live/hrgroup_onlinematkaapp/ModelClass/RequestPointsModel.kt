package com.live.hrgroup_onlinematkaapp.ModelClass
import com.google.gson.annotations.SerializedName


data class RequestPointsModel(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: UserPoints
){
    data class UserPoints(

        @SerializedName("id") val id: Int,
        @SerializedName("points") val points: Int,
        @SerializedName("payment_account") val paymentAccount: Int
    )
}