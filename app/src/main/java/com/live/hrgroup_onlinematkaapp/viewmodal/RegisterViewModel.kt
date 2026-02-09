package com.live.hrgroup_onlinematkaapp.viewmodal

import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.live.hrgroup_onlinematkaapp.HomeScreen
import com.live.hrgroup_onlinematkaapp.Loginscreen
import com.live.hrgroup_onlinematkaapp.ModelClass.RegisterModel
import com.live.hrgroup_onlinematkaapp.Util.ProgressBarUtils
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterViewModel:ViewModel() {
    val retrofitClass=RetrofitClass()

    var rname:String?=null
    var rphone:String?=null
    var rpin:String?=null
    var rpassword:String?=null

    fun onRegister(view: View){
        viewModelScope.launch {
//            if (rname.isNullOrEmpty()){
//                Toast.makeText(view.context,"please enter name",Toast.LENGTH_SHORT).show()
//            }
//            if (rphone.isNullOrEmpty()){
//                Toast.makeText(view.context,"please enter mobile number",Toast.LENGTH_SHORT).show()
//            }
//            if (rpin.isNullOrEmpty() ){
//                Toast.makeText(view.context,"please enter pin",Toast.LENGTH_SHORT).show()
//            }
//            if (rpassword.isNullOrEmpty()){
//                Toast.makeText(view.context,"please enter password",Toast.LENGTH_SHORT).show()
//            }
             if (!rname.isNullOrEmpty() && !rphone.isNullOrEmpty() && !rpin.isNullOrEmpty() && !rpassword.isNullOrEmpty()){
                if(rphone!!.length < 10){
                    Toast.makeText(view.context,"please enter 10 digit mobile number",Toast.LENGTH_SHORT).show()
                }
                else if(rpassword!!.length <6)
                {
                    Toast.makeText(view.context,"please enter minimum 6 digit password",Toast.LENGTH_SHORT).show()
                }
                else if(rpin!!.length <4)
                {
                    Toast.makeText(view.context,"please enter 4 digit pin",Toast.LENGTH_SHORT).show()
                }
                else{
                    val intValue = rpin?.toInt()
//            VibrationUtil.vibrate(applicationContext, 100)
//                retrofitClass.postData(rname, rphone,rpassword, intValue)
                    ProgressBarUtils.showProgressBar(view.context,"signing in")
                    val call = retrofitClass.apiService().registerUser(rname, rphone, rpassword, intValue)

                    call.enqueue(object : Callback<RegisterModel> {
                        override fun onResponse(call: Call<RegisterModel>, response: Response<RegisterModel>) {
                            if (response.isSuccessful) {
                                val data : RegisterModel? =response.body()
                                if (data != null)
                                {
                                    val sp = view.context.getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE).edit()
                                    sp.putInt("id", data.users.id)
                                    sp.putString("username", data.users.contact)
                                    sp.putBoolean("onlineStatus", true)
                                    sp.apply()
                                    ProgressBarUtils.hideProgressBar()
                                    val intent = Intent(view.context, HomeScreen::class.java)
                                    startActivity(view.context,intent,null)
                                    Toast.makeText(view.context,"successful",Toast.LENGTH_SHORT).show()
                                }
                                else
                                {
                                    ProgressBarUtils.hideProgressBar()
                                    Toast.makeText(view.context,"uccessful",Toast.LENGTH_SHORT).show()
                                }
                            }
                            else {
                                ProgressBarUtils.hideProgressBar()
                                Toast.makeText(view.context,"unsuccessful",Toast.LENGTH_SHORT).show()

                            }
                        }
                        override fun onFailure(call: Call<RegisterModel>, t: Throwable) {
                            ProgressBarUtils.hideProgressBar()
                            Toast.makeText(view.context,"$t",Toast.LENGTH_SHORT).show()

                        }
                    })
                }
        }



        }

    }

    fun onlogin(view: View){
        val intent=Intent(view.context,Loginscreen::class.java)
        startActivity(view.context,intent,null)
    }
}