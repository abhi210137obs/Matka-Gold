package com.live.hrgroup_onlinematkaapp.ModelClass

data class GameRate(
    val data: List<Data>,
    val message: String,
    val status: Boolean
){
    data class Data(
        val bid_points: Int,
        val created_at: String,
        val created_by: Int,
        val game_type: String,
        val rateId: Int,
        val status: Int,
        val typeId: Int,
        val updated_at: String,
        val winning_by_x: Int,
        val winning_points: Int
    )
}