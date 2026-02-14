package com.live.hrgroup_onlinematkaapp.viewmodal

import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.live.hrgroup_onlinematkaapp.ForgotPassword
import com.live.hrgroup_onlinematkaapp.HomeScreen
import com.live.hrgroup_onlinematkaapp.Loginscreen
import com.live.hrgroup_onlinematkaapp.ModelClass.Responslogin
import com.live.hrgroup_onlinematkaapp.RegisterScreen
import com.live.hrgroup_onlinematkaapp.Util.ProgressBarUtils
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginViewModel:ViewModel() {
    val retrofitClass= RetrofitClass()
    var lphone:String?=null
    var lpassword:String?=null

    fun forgotPassword(view: View){
        val intent=Intent(view.context,ForgotPassword::class.java)
        startActivity(view.context, intent, null)
    }

    fun onLogin(view: View){
        val intent = Intent(view.context, HomeScreen::class.java)
        startActivity(view.context,intent,null)
//        viewModelScope.launch {
//
//            val call = retrofitClass.apiService().loginUser(lphone, lpassword)
//            call.enqueue(object : Callback<Responslogin> {
//                override fun onResponse(call: Call<Responslogin>, response: Response<Responslogin>) {
//                    if (response.isSuccessful) {
//                        ProgressBarUtils.hideProgressBar()
//                        val data: Responslogin? = response.body()
//                        if (data?.data != null) {
//
//                            val sp = view.context.getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE).edit()
//                            sp.putInt("id", data.data.id)
//                            sp.putString("username", data.data.contact)
//                            sp.putBoolean("onlineStatus", true)
//                            sp.apply()
//                            Toast.makeText(view.context, "LOG IN", Toast.LENGTH_SHORT).show()
//
//                            val intent = Intent(view.context, HomeScreen::class.java)
//                            startActivity(view.context,intent,null)
////                            view.context.finish()
//                        } else {
//                            // Handle null response body or null data
//                            ProgressBarUtils.hideProgressBar()
//                            Toast.makeText(view.context, "Login failed Wrong password ", Toast.LENGTH_SHORT).show()
//                        }
//                    } else {
//                        ProgressBarUtils.hideProgressBar()
//                        Toast.makeText(view.context, "Something went wrong", Toast.LENGTH_SHORT).show()
//                    }
//                }
//                override fun onFailure(call: Call<Responslogin>, t: Throwable) {
//                    Toast.makeText(view.context, "failed", Toast.LENGTH_SHORT).show()
//                }
//            })
//        }
    }
    fun onRegister(view:View){
        val intent=Intent(view.context,RegisterScreen::class.java)
        startActivity(view.context, intent, null)

    }

    override fun onCleared() {
        super.onCleared()
        // Perform cleanup tasks here, release resources, etc.
    }

}