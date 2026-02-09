package com.live.hrgroup_onlinematkaapp.ModelClass

data class UserProfile(
    val `data`: Data,
    val message: String,
    val status: Boolean
){
    data class Data(
        val contact: String,
        val email: String,
        val id: Int,
        val image: String,
        val name: String,
        val points: Any,
        val status: Int
    )
}