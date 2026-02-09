package com.live.hrgroup_onlinematkaapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.databinding.ActivityForgotPasswordBinding
import com.live.hrgroup_onlinematkaapp.viewmodal.ForgotPasswordViewModal

class ForgotPassword : AppCompatActivity() {
    lateinit var binding:ActivityForgotPasswordBinding
    val viewmodel:ForgotPasswordViewModal by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=DataBindingUtil.setContentView(this,R.layout.activity_forgot_password)
        binding.forgotpassword=viewmodel
        viewmodel.fetchData()
        // Observe LiveData objects in your activity or fragment



    }
}