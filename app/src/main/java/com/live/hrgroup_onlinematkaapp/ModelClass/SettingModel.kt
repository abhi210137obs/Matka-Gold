package com.live.hrgroup_onlinematkaapp.ModelClass

import com.google.gson.annotations.SerializedName

data class SettingModel(
    @SerializedName("data")
    val data:Data,
    @SerializedName("message")
    val message: String,
    @SerializedName("status")
    val status: Boolean
){
    data class Data(
        val appURL: String,
        val contact: Any,
        val created_at: String,
        val email: Any,
        val hide_ui: Int,
        val id: Int,
        val maxBidAmount: Int,
        val maxDeposite: Int,
        val maxWithdraw: Int,
        val minBidAmount: Int,
        val minDeposite: Int,
        val minWithdraw: Int,
        val shareMessage: Any,
        val underMaintenance: Int,
        val updated_at: String,
        val upiId: String,
        val upiName: String,
        val websiteName: String,
        val welcomeBonus: Int,
        val withdrawCloseTime: String,
        val withdrawOpenTime: String
    )

}
