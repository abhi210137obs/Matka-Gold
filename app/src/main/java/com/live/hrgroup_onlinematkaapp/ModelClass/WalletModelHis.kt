package com.live.hrgroup_onlinematkaapp.ModelClass


data class WalletModelHis(
    val `data`: List<Data>,
    val message: String,
    val status: Boolean
){
    data class Data(
        val created_at: String,
        val game_id: Any,
        val note: String,
        val paymentType: Any,
        val points: Int,
        val status: Int,
        val transaction_id: Int,
        val type: Int,
        val updated_at: String,
        val userName: String,
        val userPhone: String,
        val user_id: Int
    )

}