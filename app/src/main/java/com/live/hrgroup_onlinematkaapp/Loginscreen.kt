package com.live.hrgroup_onlinematkaapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.databinding.ActivityLoginscreenBinding
import com.live.hrgroup_onlinematkaapp.viewmodal.LoginViewModel

class Loginscreen : AppCompatActivity() {

    private lateinit var binding: ActivityLoginscreenBinding
//    private lateinit var sharedPreferences: SharedPreferences
    val viewModal:LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this,R.layout.activity_loginscreen)
        binding.login=viewModal
        binding.lifecycleOwner=this

    }

    override fun onPause() {
        super.onPause()
        finish()
    }

}
