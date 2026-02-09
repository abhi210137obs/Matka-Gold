package com.live.hrgroup_onlinematkaapp.ModelClass

import com.google.gson.annotations.SerializedName
import retrofit2.http.Field


data class AccountRequestModel(
    @SerializedName("status") val status: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: UserAccount

) {

    data class UserAccount(
        @SerializedName("id") val id: Int,
        @SerializedName("acc_type") val acc_type: String,
        @SerializedName("acc_name") val tiHolderName: String,
        @SerializedName("bank_name") val tiBankName: String,
        @SerializedName("bank_acc_no") val tiAccountNumber: String,
        @SerializedName("ifsc_code") val IfscCode: String,
        @SerializedName("bank_branch") val tiBranchAddress: String
    )}


