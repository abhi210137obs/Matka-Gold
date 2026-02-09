package com.live.hrgroup_onlinematkaapp.ModelClass

data class BidHistoryModel(
    val `data`: List<Data>,
    val message: String,
    val status: Boolean
){
    data class Data(
        val bid_id: Int,
        val close_digit: Int,
        val close_pana: Int,
        val created_at: String,
        val gameName: String,
        val gameType: String,
        val game_id: Int,
        val game_type: Int,
        val isWinner: Int,
        val open_digit: Int,
        val open_pana: Int,
        val points: Int,
        val session: Int,
        val updated_at: String,
        val userName: String,
        val userPhone: String,
        val user_id: Int
    )
}