package com.live.hrgroup_onlinematkaapp.API


import com.live.hrgroup_onlinematkaapp.ModelClass.AccountRequestModel
import com.live.hrgroup_onlinematkaapp.ModelClass.AddFundModel
import com.live.hrgroup_onlinematkaapp.ModelClass.BannerModel
import com.live.hrgroup_onlinematkaapp.ModelClass.BidHistoryModel
import com.live.hrgroup_onlinematkaapp.ModelClass.BidModel
import com.live.hrgroup_onlinematkaapp.ModelClass.ForgetPasswordModel
import com.live.hrgroup_onlinematkaapp.ModelClass.GameDataResponse
import com.live.hrgroup_onlinematkaapp.ModelClass.GameRate
import com.live.hrgroup_onlinematkaapp.ModelClass.GetUserPointModel
import com.live.hrgroup_onlinematkaapp.ModelClass.PaymentSpinnerModel
import com.live.hrgroup_onlinematkaapp.ModelClass.RegisterModel
import com.live.hrgroup_onlinematkaapp.ModelClass.RequestPointsModel
import com.live.hrgroup_onlinematkaapp.ModelClass.Responslogin
import com.live.hrgroup_onlinematkaapp.ModelClass.ResultModel
import com.live.hrgroup_onlinematkaapp.ModelClass.SettingModel
import com.live.hrgroup_onlinematkaapp.ModelClass.UpiRequestModel
import com.live.hrgroup_onlinematkaapp.ModelClass.UserProfile
import com.live.hrgroup_onlinematkaapp.ModelClass.UserProfileResponse
import com.live.hrgroup_onlinematkaapp.ModelClass.VerifyBalanceModel
import com.live.hrgroup_onlinematkaapp.ModelClass.WalletModelHis
import com.live.hrgroup_onlinematkaapp.ModelClass.WinHistoryModel

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {


    @FormUrlEncoded
    @POST("signup")
    fun registerUser(
        @Field("name") name: String?,
        @Field("contact") contact: String?,
        @Field("password") password: String?,
        @Field("pin") pin: Int?
    ): Call<RegisterModel>


    @FormUrlEncoded
    @POST("signin")
    fun loginUser(
        @Field("username") username: String?,
        @Field("password") password: String?
    ): Call<Responslogin>

    @FormUrlEncoded
    @POST("verifyBalance")
    fun verifyBalance(
        @Field("user_id") status: Int,
        @Field("points") points: Int
    ): Call<VerifyBalanceModel>


    @FormUrlEncoded
    @POST("profile/update")
    fun updateProfile(
        @Field("user_id") user_id: Int,
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("contact") contact: String
    ): Call<UserProfileResponse>




    @FormUrlEncoded
    @POST("bid")
    fun bid(
        @Field("user_id") user_id: Int,
        @Field("game_id") game_id: Int,
        @Field("game_type") game_type: Int,
        @Field("session") session: Int?,
        @Field("open_pana") open_pana: Int?,
        @Field("open_digit") open_digit: Int?,
        @Field("close_pana") close_pana: Int?,
        @Field("close_digit") close_digit: Int?,
        @Field("points") points: Int
    ): Call<BidModel>


    @FormUrlEncoded
    @POST("user/payments/accounts/add")
    fun setBankDetails(
        @Field("user_id") user_id: Int,
        @Field("acc_type") acc_type: String,
        @Field("acc_name") tiHolderName: String,
        @Field("bank_name") tiBankName: String,
        @Field("bank_acc_no") tiAccountNumber: String,
        @Field("ifsc_code") IfscCode: String,
        @Field("bank_branch") tiBranchAddress: String): Call<AccountRequestModel>

    @FormUrlEncoded
    @POST("user/payments/accounts/add")
    fun setUPIDetails(
        @Field("user_id") user_id: Int,
        @Field("acc_type") acc_type: String,
        @Field("acc_name") username: String,
        @Field("upi_id") upiID: String,
        @Field("upi_no") upiNO: Long,
        @Field("upi_type") upiType: String):Call<UpiRequestModel>

    @FormUrlEncoded
    @POST("user/withdrawals/request")
    fun getRequestWithdrawal(
        @Field("user_id") userId: Int,
        @Field("points") Points:Int,
        @Field("payment_account") paymentAccount: Int
    ):Call<RequestPointsModel>


    @FormUrlEncoded
    @POST("forgetPassword")
    fun forgetPassword(@Field("username") username: String?) :Call<ForgetPasswordModel>


    @FormUrlEncoded
    @POST("verifyOTPandChangePass")
    fun verifyOtp(@Field("username") username: String?,
                  @Field("otp") otp: String?,
                  @Field("password") password: String?,
                  @Field("confpass") confpass: String?
    ) :Call<ForgetPasswordModel>

    @FormUrlEncoded
    @POST("user/wallet/addFund")
    fun addFund(
        @Field("note") note: String,
        @Field("points") points:Float,
        @Field("user_id") userId: Int,

        ): Call<AddFundModel>


    @GET("user/wallet/transactions")
    fun getWalletTransactions(@Query("user_id") userId: Int): Call<WalletModelHis>

    @GET("sliders")
    fun bannerAPI(): Call<BannerModel>

    @GET("games")
    fun gameAPI(): Call<GameDataResponse>

    @GET("user/wallet/getFund")
    fun getUserPoint(@Query("user_id") userId: Int): Call<GetUserPointModel>

    @GET("user/bids")
    fun getBidHistory(@Query("user_id") userId: Int): Call<BidHistoryModel>


    @GET("games/users/winners")
    fun getWinHistory(@Query("user_id") userId: Int): Call<WinHistoryModel>

    @GET("profile")
    fun getUserProfile(@Query("user_id") userId: Int): Call<UserProfile>

    @GET("games/rates")
    fun getRateGame(): Call<GameRate>

    @GET("settings")
    fun getSetting() : Call<SettingModel>

    @GET("user/payments/accounts")
    fun getPaymentSpinner(@Query("user_id") userId: Int): Call<PaymentSpinnerModel>

    @GET("games/results")
    fun getResult(@Query("gameId") gameId:Int): Call<ResultModel>



}

