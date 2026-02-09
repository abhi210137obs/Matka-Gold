package com.live.hrgroup_onlinematkaapp.ModelClass

data class BannerModel(
    val `data`: List<Data>,
    val message: String,
    val status: Boolean
){

    data class Data(
        val createdBy: Int,
        val created_at: String,
        val id: Int,
        val sliderImage: String,
        val sliderStatus: Int,
        val sliderTitle: String,
        val updated_at: String
    )
}