package com.live.hrgroup_onlinematkaapp.retrofitclass
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.MenuItem
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import com.live.hrgroup_onlinematkaapp.API.ApiService
import com.live.hrgroup_onlinematkaapp.API.RetrofitClient
import com.live.hrgroup_onlinematkaapp.Loginscreen
import com.live.hrgroup_onlinematkaapp.ModelClass.BannerModel
import com.live.hrgroup_onlinematkaapp.ModelClass.BidHistoryModel
import com.live.hrgroup_onlinematkaapp.ModelClass.BidModel
import com.live.hrgroup_onlinematkaapp.ModelClass.ForgetPasswordModel
import com.live.hrgroup_onlinematkaapp.ModelClass.GameDataResponse
import com.live.hrgroup_onlinematkaapp.ModelClass.GameRate
import com.live.hrgroup_onlinematkaapp.ModelClass.GetUserPointModel
import com.live.hrgroup_onlinematkaapp.ModelClass.RegisterModel
import com.live.hrgroup_onlinematkaapp.ModelClass.RequestPointsModel
import com.live.hrgroup_onlinematkaapp.ModelClass.ResultModel
import com.live.hrgroup_onlinematkaapp.ModelClass.SettingModel
import com.live.hrgroup_onlinematkaapp.ModelClass.UserProfile
import com.live.hrgroup_onlinematkaapp.ModelClass.VerifyBalanceModel
import com.live.hrgroup_onlinematkaapp.ModelClass.WalletModelHis
import com.live.hrgroup_onlinematkaapp.ModelClass.WinHistoryModel
import com.live.hrgroup_onlinematkaapp.Util.ProgressBarUtils
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

import java.text.SimpleDateFormat
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class RetrofitClass {

    fun apiService(): ApiService {
        return RetrofitClient.getInstance().create(ApiService::class.java)
    }


        fun postData(name: String?, contact: String?, password: String?, email: Int?) {
        val call = apiService().registerUser(name, contact, password, email)

        call.enqueue(object : Callback<RegisterModel> {
            override fun onResponse(call: Call<RegisterModel>, response: Response<RegisterModel>) {
                if (response.isSuccessful) {
                } else {
                }
            }

            override fun onFailure(call: Call<RegisterModel>, t: Throwable) {
//                Toast.makeText(this@RegisterScreen, t.toString(), Toast.LENGTH_SHORT).show()
            }
        })
    }

        fun fetchVerifyUserBalance(userid: Int, points: Int, onResponse: (VerifyBalanceModel) -> Unit, onError: (String) -> Unit) {
            val apiService = apiService()
            val call = apiService.verifyBalance(userid, points)
            call.enqueue(object : Callback<VerifyBalanceModel?> {
                override fun onResponse(call: Call<VerifyBalanceModel?>, response: Response<VerifyBalanceModel?>) {
                    if (response.isSuccessful) {
                        val data = response.body()
                        if (data != null) {
                            if (data.status) {
                                onResponse(data)
                            } else {
                                onError("error")
                            }
                        } else {
                            onError("data not found")
                        }
                    } else {
                        onError("Plz Add Points")
                    }
                }

                override fun onFailure(call: Call<VerifyBalanceModel?>, t: Throwable) {
                    onError(t.toString())
                }
            })
        }

        fun fetchGetBid(userid: Int, gameId: Int, gameType: Int, session: Int?, openPana: Int?, openDigit: Int?, closePana: Int?, closeDigit: Int?, points: Int,
                        onResponse: (String) -> Unit,
                        onError: (String) -> Unit) {
//            ProgressBarUtils.showProgressBar(context, "Loading...")

            val apiservice = apiService()
            val call: Call<BidModel> = apiservice.bid(userid, gameId, gameType, session, openPana, openDigit, closePana, closeDigit, points)
            call.enqueue(object : Callback<BidModel> {
                override fun onResponse(call: Call<BidModel>, response: Response<BidModel>) {
                    if (response.isSuccessful) {
                        val data: BidModel? = response.body()
                        if (data != null) {
                            if (data.status) {
                                onResponse(data.message)
//                                ProgressBarUtils.hideProgressBar()
//                                Toast.makeText(context, "Bid Successful", Toast.LENGTH_SHORT).show()
                            } else {
//                                Toast.makeText(context, data.message, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                override fun onFailure(call: Call<BidModel>, t: Throwable) {
                    onError(t.toString())
//                    Toast.makeText(context, t.toString(), Toast.LENGTH_SHORT).show()
                }
            })
        }

        fun setPointRequest(context: Context, userid: Int, points: Int, accId: Int) {
            fetchVerifyUserBalance(userid, points,
                onResponse = { data ->
                    if (data.status) {
                        fetchSetPointsRequest(userid, points, accId, context)
                    }
                }, onError = { errorMessage ->
                    Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                })

        }

        fun fetchSetPointsRequest(userid: Int, points: Int, accId: Int, context: Context) {
            val apiService = apiService()
            val call: Call<RequestPointsModel> = apiService.getRequestWithdrawal(userid, points, accId)

            call.enqueue(object : Callback<RequestPointsModel> {
                override fun onResponse(call: Call<RequestPointsModel>, response: Response<RequestPointsModel>) {
                    if (response.isSuccessful) {
                        val data: RequestPointsModel? = response.body()
                        if (data != null) {
                            if (data.status) {
                                Toast.makeText(context, data.message, Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, data.message, Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        Toast.makeText(context, "Unsuccessful response: " + response.code(), Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<RequestPointsModel>, t: Throwable) {
                    Toast.makeText(context, t.toString(), Toast.LENGTH_SHORT).show()
                }
            })
        }

        fun fetchGameData(onResponse: (List<GameDataResponse.Game>) -> Unit, onError: (String) -> Unit) {
            val apiservice = apiService()
            val call: Call<GameDataResponse> = apiservice.gameAPI()

            call.enqueue(object : Callback<GameDataResponse> {
                override fun onResponse(call: Call<GameDataResponse>, response: Response<GameDataResponse>) {
                    if (response.isSuccessful) {
                        val gameDataResponse: GameDataResponse? = response.body()
                        if (gameDataResponse != null && gameDataResponse.status) {
                            val gameList: List<GameDataResponse.Game> = gameDataResponse.data

                            if (gameList.isNotEmpty()) {
                                onResponse(gameList)
                            } else {
                                onError("empty game")
                            }
                        } else {
                            onError("unsuccessful response or empty data")
                        }
                    } else {
                        onError("unsuccessful response")
                    }
                }

                override fun onFailure(call: Call<GameDataResponse>, t: Throwable) {
                    onError("Failed Request")
                }
            })
        }




        fun fetchSlider(onResponse: (List<BannerModel.Data>) -> Unit, onError: (String) -> Unit) {
            val call: Call<BannerModel> = apiService().bannerAPI()
            call.enqueue(object : Callback<BannerModel> {
                override fun onResponse(call: Call<BannerModel>, response: Response<BannerModel>) {
                    ProgressBarUtils.hideProgressBar() // Assuming ProgressBarUtils is a class/method to manage progress bar visibility
                    if (response.isSuccessful) {
                        val bannerModel: BannerModel? = response.body()
                        val sliderDataList: List<BannerModel.Data>? = bannerModel?.data

                        if (!sliderDataList.isNullOrEmpty()) {
//                            val adapter = SliderAdapter(sliderDataList)
//                            slider.setSliderAdapter(adapter)
                            onResponse(sliderDataList)
//                            slider.startAutoCycle()
//                            slider.visibility = View.VISIBLE
                        } else {
                            onError("error")
                            // Handle case where sliderDataList is empty
                        }
                    } else {
                        // Handle unsuccessful response
                    }
                }

                override fun onFailure(call: Call<BannerModel>, t: Throwable) {
                    ProgressBarUtils.hideProgressBar() // Assuming ProgressBarUtils is a class/method to manage progress bar visibility
                    // Handle failure
                }
            })
        }

        fun fetchDataSetting(onResponse: (SettingModel.Data) -> Unit, onError: (String) -> Unit) {
            val apiservice = apiService()
            val call = apiservice.getSetting()
            call.enqueue(object : Callback<SettingModel> {
                override fun onResponse(call: Call<SettingModel>, response: Response<SettingModel>) {
                    if (response.isSuccessful) {
                        val settingResponse: SettingModel? = response.body()
                        if (settingResponse != null && settingResponse.status) {
                            val settingList: SettingModel.Data = settingResponse.data
                            onResponse(settingList)
                        } else {
                            onError("Response body is null")
                        }
                    } else {
                        onError("Unsuccessful response: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<SettingModel>, t: Throwable) {
                    onError(t.toString())
                }
            })
        }

        suspend fun getwhatsappNo(requireContext: Context): SettingModel.Data {
            return suspendCoroutine { continuation ->
                fetchDataSetting(
                    onResponse = { result ->
                        continuation.resume(result)
                    },
                    onError = { errorMessage ->
                        Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
                    })
            }
        }

        suspend fun getAppUrl(requireContext: Context): String {
            return suspendCoroutine { continuation ->
                fetchDataSetting(
                    onResponse = { result ->
                        continuation.resume(result.appURL)
                    },
                    onError = { errorMessage ->
                        Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
                    })
            }
        }

        fun withdrawTime(openTime: TextView, closeTime: TextView, minWithdraw: TextView, requireContext: Context) {
            fetchDataSetting(onResponse = { result ->
                openTime.text = "Withdraw Open time is " + timeFormat(result.withdrawOpenTime)
                closeTime.text = "Withdraw Close time is " + timeFormat(result.withdrawCloseTime)
                minWithdraw.text = "Minimum withdraw Points are" + result.minWithdraw.toString()
            }
            ) { errorMessage ->
                Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
            }
        }
        suspend fun addPoint(requireContext: Context):Int {
            return suspendCoroutine { continuation ->
                fetchDataSetting(onResponse = { result ->
                    continuation.resume(result.minDeposite)
                }
                ) { errorMessage ->
                    Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
                }
            }
        }

        suspend fun minbid(requireContext: Context):Int {
            return suspendCoroutine { continuation ->
                fetchDataSetting(onResponse = { result ->
                    continuation.resume(result.minBidAmount)
                }
                ) { errorMessage ->
                    Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
                }
            }
        }

        suspend fun hideView(): Int {
            return suspendCoroutine { continuation ->
                fetchDataSetting(onResponse = { result ->
                    continuation.resume(result.hide_ui)
                },
                    onError = { errorMessage ->
                        continuation.resumeWithException(Exception(errorMessage))
                    })
            }

        }

        fun fetchDataAndHandleResponse(userid: Int, onResponse: (String) -> Unit, onError: (String) -> Unit) {
            val call = apiService().getUserPoint(userid)

            call.enqueue(object : Callback<GetUserPointModel> {
                override fun onResponse(call: Call<GetUserPointModel>, response: Response<GetUserPointModel>) {
                    if (response.isSuccessful) {
                        val data = response.body()
                        if (data != null) {
                            onResponse(data.data.toString())
                        } else {
                            onError("Response body is null")
                        }
                    } else {
                        onError("Unsuccessful response: ${response.code()}")
                    }
                }
                override fun onFailure(call: Call<GetUserPointModel>, t: Throwable) {
                    onError(t.toString())
                }
            })
        }

        fun getUserPointWallet(userid: Int, txPoint: TextView, requireContext: Context) {
            fetchDataAndHandleResponse(userid,
                onResponse = { result ->
                    txPoint.text = result
                },
                onError = { errorMessage ->
                    Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
                }
            )
        }

        fun fetchUserPointHome(item: MenuItem, userid: Int, requireContext: Context) {
            fetchDataAndHandleResponse(userid,
                onResponse = { result ->
                    item.title = result

                },
                onError = { errorMessage ->
                    Toast.makeText(requireContext, errorMessage, Toast.LENGTH_SHORT).show()
                }
            )
        }

        fun fetchUserProfile(userid: Int, onResponse: (UserProfile.Data) -> Unit, onError: (String) -> Unit) {
            val call = apiService().getUserProfile(userid)

            call.enqueue(object : Callback<UserProfile> {
                override fun onResponse(call: Call<UserProfile>, response: Response<UserProfile>) {
                    if (response.isSuccessful) {
                        val data = response.body()
                        if (data != null) {
                            val userData: UserProfile.Data = data.data
                            onResponse(userData)
                        } else {
                            onError("Response body is null")
                        }
                    } else {
                        onError("Unsuccessful response: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<UserProfile>, t: Throwable) {
                    onError(t.toString())
                }
            })
        }

        fun getNameAndEmail(userid: Int, context: Context, textViewName: TextView, textViewEmail: TextView) {
            fetchUserProfile(userid,
                onResponse = { result ->
                    textViewName.text = result.name
                    textViewEmail.text = result.email
//                Toast.makeText(context,"${result.id}",Toast.LENGTH_SHORT).show()
                }, onError = { errorMessage ->
                    Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()

                })

        }

        suspend fun getProfileData(userid: Int): UserProfile.Data? {
            return suspendCoroutine { continuation ->
                fetchUserProfile(userid,
                    onResponse = { result ->
                        continuation.resume(result)
                    },
                    onError = { errorMessage ->
                        continuation.resumeWithException(Exception(errorMessage))
                    }
                )
            }
        }


        fun fetchResult(gameId: Int, onResponse: (ResultModel) -> Unit, onError: (String) -> Unit) {

            val call = apiService().getResult(gameId)
            call.enqueue(object : Callback<ResultModel> {
                override fun onResponse(call: Call<ResultModel>, response: Response<ResultModel>) {
                    if (response.isSuccessful) {
                        val result = response.body()
                        if (result != null) {
                            onResponse(result)
                        } else {
                            onError("result not found")
                        }
                    } else {
                        onError("no response available")
                    }
                }

                override fun onFailure(call: Call<ResultModel>, t: Throwable) {
                    onError("failed")
                }
            })
        }

        fun fetchForgetPassword(userName: String?, onResponse: (String) -> Unit, onError: (String) -> Unit) {

            val call = apiService().forgetPassword(userName)
            call.enqueue(object : Callback<ForgetPasswordModel> {
                override fun onResponse(call: Call<ForgetPasswordModel>, response: Response<ForgetPasswordModel>) {
                    if (response.isSuccessful) {
                        val data = response.body()
                        if (data != null) {
                            onResponse(data.message)
//                            if (data.message == "User not registered!!") {
////                                Toast.makeText(context, data.message, Toast.LENGTH_SHORT).show()
//
//                            } else if (data.message == "Failed to sent OTP on ($userName)") {
////                                Toast.makeText(context, data.message, Toast.LENGTH_SHORT).show()
//
//                            } else {
//
//                            }
                        } else {
//                            Toast.makeText(context, "user not found", Toast.LENGTH_SHORT).show()
                        }
                    } else {
//                        Toast.makeText(context, "failed", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<ForgetPasswordModel>, t: Throwable) {
//                    Toast.makeText(context, t.toString(), Toast.LENGTH_SHORT).show()
                }
            })
        }

        fun fetchBidHistory(user_id: Int,onResponse: (List<BidHistoryModel.Data>) -> Unit,onError: (String) -> Unit) {
        val apiService = RetrofitClient.getInstance().create(ApiService::class.java)
        val retrofitData = apiService.getBidHistory(user_id)

        retrofitData.enqueue(object : Callback<BidHistoryModel> {
            override fun onResponse(call: Call<BidHistoryModel>, response: Response<BidHistoryModel>) {
                if (response.isSuccessful) {
                    val bidHistoryModel: BidHistoryModel? = response.body()
                    val DataList: List<BidHistoryModel.Data>? =bidHistoryModel?.data
                    if (DataList != null && DataList.isNotEmpty()){
                        onResponse(DataList)
                    }
                }
                else{
                    onError("failed")
                }
            }
            override fun onFailure(call: Call<BidHistoryModel?>, t: Throwable) {
                Log.d("HomeFragment", "onFailure ${t.message}")
            }
        })
    }

     fun fetchWalletTransactions(user_id: Int, onResponse: (List<WalletModelHis.Data>) -> Unit, onError: (String) ->Unit) {
        val apiService = RetrofitClient.getInstance().create(ApiService::class.java)
        val retrofitData = apiService.getWalletTransactions(user_id)

        retrofitData.enqueue(object : Callback<WalletModelHis> {
            override fun onResponse(
                call: Call<WalletModelHis>,
                response: Response<WalletModelHis>
            ) {
                if (response.isSuccessful) {
                    val walletModelHis: WalletModelHis? = response.body()
                    val DataList: List<WalletModelHis.Data>? = walletModelHis?.data
                    if (DataList != null && DataList.isNotEmpty()) {
                        onResponse(DataList)
                    }
                } else {
//                    Toast.makeText(context, "Response body is null", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<WalletModelHis?>, t: Throwable) {
                Log.d("HomeFragment", "onFailure ${t.message}")
            }
        })


    }



    fun fetchVerifyPassword(userName: String?, opt: String?, password: String?, confirmPassword: String?, context: Context) {
            val apiService = apiService()
            val call = apiService.verifyOtp(userName, opt, password, confirmPassword)

            call.enqueue(object : Callback<ForgetPasswordModel> {
                override fun onResponse(call: Call<ForgetPasswordModel>, response: Response<ForgetPasswordModel>) {
                    if (response.isSuccessful) {
                        val data = response.body()
                        if (data != null) {
                            Toast.makeText(context, data.message, Toast.LENGTH_SHORT).show()
                            val intent = Intent(context, Loginscreen::class.java)
                            context.startActivity(intent)
                        }
                    }
                }
                override fun onFailure(call: Call<ForgetPasswordModel>, t: Throwable) {
                    Toast.makeText(context, t.toString(), Toast.LENGTH_SHORT).show()
                }
            })
        }


    fun fetchWinHistory(user_id: Int,onResponse: (List<WinHistoryModel.Data>) -> Unit,onError: (String) -> Unit) {
        val apiService = RetrofitClient.getInstance().create(ApiService::class.java)
        val retrofitData = apiService.getWinHistory(user_id)

        retrofitData.enqueue(object : Callback<WinHistoryModel> {
            override fun onResponse(call: Call<WinHistoryModel>, response: Response<WinHistoryModel>) {
                if (response.isSuccessful) {
                    val winHistoryModel: WinHistoryModel? = response.body()
                    val dataList: List<WinHistoryModel.Data>? = winHistoryModel?.data
                    if (dataList != null && dataList.isNotEmpty()) {
                        onResponse(dataList)
                    } else {
                        onError("No data available")
                    }
                } else {
                    Log.e("WinHistoryFragment", "Unsuccessful response: ${response.code()}")
                    onError("Failed to get data")
                }
            }
            override fun onFailure(call: Call<WinHistoryModel>, t: Throwable) {
                Log.e("WinHistoryFragment", "Failed to fetch data: ${t.message}")
            }
        })
    }


    fun fetchGetRate(onResponse: (List<GameRate.Data>) -> Unit,onError: (String) -> Unit) {
        val apiService = RetrofitClient.getInstance().create(ApiService::class.java)
        val call: Call<GameRate> = apiService.getRateGame()

        call.enqueue(object : Callback<GameRate> {
            override fun onResponse(call: Call<GameRate>, response: Response<GameRate>) {
                if (response.isSuccessful) {
                    val rategame: GameRate? = response.body()
                    if (rategame != null && rategame.status) {
                        val gameList: List<GameRate.Data>? = rategame.data

                        if (gameList != null && gameList.isNotEmpty()) {
                            onResponse(gameList)
                        } else {
                            onError("empty game")
//                            Toast.makeText(context, "empty game", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        onError("unsuccessful response or empty data")
//                        Toast.makeText(context, "unsuccessful response or empty data", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    onError("unsuccessful response")
//                    Toast.makeText(context, "unsuccessful response", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<GameRate>, t: Throwable) {
                onError(t.toString())
//                Toast.makeText(context, t.toString(), Toast.LENGTH_SHORT).show()
            }
        })
    }



    fun disableOpenRadio( radiaId1: RadioButton, position: Int?) {
        fetchGameData(onResponse = { result ->
            val ftime: LocalTime = LocalTime.of(0, 0, 0)
            val t = ftime.toString()
            val gtime = LocalTime.now()
            val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            val time = gtime.format(formatter)
            val open = result[position!!].openTime
            if (time.isNotEmpty()) {
                radiaId1.isEnabled = time > t && time < open
            }
            else{
                radiaId1.isEnabled=false
            }
        }, onError = { errorMessage ->
        })
    }







    fun timeFormatting(time: String): String {
            val formatter = SimpleDateFormat("HH:mm")
            return time.format(formatter)
        }

        private fun timeFormat(openTime: String): String {
            val openInputFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
            val openTimeDate = openInputFormat.parse(openTime)
            val openOutputFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
            return openTimeDate?.let { openOutputFormat.format(it) }.toString()

        }


    }

