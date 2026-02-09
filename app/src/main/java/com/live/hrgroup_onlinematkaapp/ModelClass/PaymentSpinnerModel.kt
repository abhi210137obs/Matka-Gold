package com.live.hrgroup_onlinematkaapp.ModelClass

data class PaymentSpinnerModel(
    val data: List<Data>,
    val message: String,
    val status: Boolean
){


    data class Data(
        val acc_id: Int,
        val acc_name: String,
        val acc_type: String,
        val bank_acc_no: String,
        val bank_branch: String,
        val bank_ifsc: String,
        val bank_name: String,
        val created_at: String,
        val updated_at: String,
        val upi_id: Any,
        val upi_no: Any,
        val upi_type: Any,
        val user_id: Int
    )
}