package com.live.hrgroup_onlinematkaapp.ModelClass

import com.google.gson.annotations.SerializedName

data class UpiRequestModel(
    @SerializedName("status") val status: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: UserUPIAccount

) {
    data class UserUPIAccount(
        @SerializedName("user_id") val id: Int,
        @SerializedName("acc_type") val acc_type: String,
        @SerializedName("acc_name") val username: String,
        @SerializedName("upi_id") val upiID:String,
        @SerializedName("upi_no") val upiNO:Int,
        @SerializedName("upi_type") val upiType:String

    )
}
