package com.live.hrgroup_onlinematkaapp.ModelClass
import com.google.gson.annotations.SerializedName

data class GameDataResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: List<Game>
) {
    data class Game(
        @SerializedName("gameId")
        val gameId: Int,

        @SerializedName("name")
        val name: String,

        @SerializedName("openTime")
        val openTime: String,

        @SerializedName("closeTime")
        val closeTime: String,

        @SerializedName("status")
        val status: Int,

        @SerializedName("created_by")
        val createdBy: Int,

        @SerializedName("created_at")
        val createdAt: String,

        @SerializedName("updated_at")
        val updatedAt: String,

        @SerializedName("result")
        val result: Result
    )

    data class Result(
        @SerializedName("openPana")
        val openPana: Int,

        @SerializedName("openDigit")
        val openDigit: Int,

        @SerializedName("closePana")
        val closePana: Int?,

        @SerializedName("closeDigit")
        val closeDigit: Int?
    )
}
