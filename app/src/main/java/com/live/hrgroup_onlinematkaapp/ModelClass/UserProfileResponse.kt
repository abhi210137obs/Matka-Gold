package com.live.hrgroup_onlinematkaapp.ModelClass

import com.google.gson.annotations.SerializedName

  data class UserProfileResponse (
        @SerializedName("status") val status: Boolean,
        @SerializedName("message") val message: String,
        @SerializedName("data") val data: UserProfile
    ) {

      data class UserProfile(
          @SerializedName("id") val id: Int,
          @SerializedName("name") val name: String,
          @SerializedName("email") val email: String,
          @SerializedName("contact") val contact: String,
          @SerializedName("image") val image: String,
          @SerializedName("status") val status: Int
      )
  }