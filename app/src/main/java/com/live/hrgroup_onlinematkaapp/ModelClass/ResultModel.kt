package com.live.hrgroup_onlinematkaapp.ModelClass

data class ResultModel(
    val data: List<Data>,
    val message: String,
    val status: Boolean
){
    data class Data(
        val closeDigit: Int,
        val closePana: Int,
        val closeResultDate: String,
        val created_at: String,
        val created_by: Int,
        val gameId: Int,
        val gameName: String,
        val openDigit: Int,
        val openPana: Int,
        val openResultDate: String,
        val resultDate: String,
        val resultId: Int,
        val updated_at: String
    )
}