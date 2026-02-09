package com.live.hrgroup_onlinematkaapp


import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil

import com.live.hrgroup_onlinematkaapp.databinding.ActivityRegisterScreenBinding
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import com.live.hrgroup_onlinematkaapp.viewmodal.RegisterViewModel


class RegisterScreen : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterScreenBinding
    val retrofit= RetrofitClass()
    val viewModel:RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= DataBindingUtil.setContentView(this,R.layout.activity_register_screen)
        binding.register=viewModel


    }
    override fun onPause() {
        super.onPause()
        finish()
    }
}