package com.live.hrgroup_onlinematkaapp.viewmodal

import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.Loginscreen
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass

class ForgotPasswordViewModal:ViewModel() {
    val retrofitClass=RetrofitClass()
    var fphone:String?=null
    var confirmPassword:String?=null
    var newPassword:String?=null
    var otp:String?=null
//    var otpTextHide : MutableLiveData<Int> = MutableLiveData(View.GONE)
//    var newPassHide = MutableLiveData<Boolean>()
//    var cPassHide = MutableLiveData<Boolean>()
//    var sentOptHide = MutableLiveData<Boolean>()
//    var submitHide = MutableLiveData<Boolean>()



    fun backtologin(view: View){
        val intent=Intent(view.context,Loginscreen::class.java)
        startActivity(view.context,intent,null)
    }
    fun fetchData(){
//        sentOptHide.postValue(true)
    }

    fun submitOtp(view: View){
        retrofitClass.fetchVerifyPassword(fphone,otp,newPassword,confirmPassword,view.context)
    }

    fun sendOtp(view: View){

        retrofitClass.fetchForgetPassword(fphone,
                                          onResponse = {result ->
                                                       Toast.makeText(view.context,result,Toast.LENGTH_SHORT).show()
                                          },
                                          onError = {})
    }
}