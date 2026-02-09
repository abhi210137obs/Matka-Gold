package com.live.hrgroup_onlinematkaapp.Bid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.bidviewmodel.JodiViewmodel
import com.live.hrgroup_onlinematkaapp.databinding.ActivityJodiDigitBinding

class JodiDigit : AppCompatActivity() {
    lateinit var binding: ActivityJodiDigitBinding
    val viewmodel: JodiViewmodel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= DataBindingUtil.setContentView(this, R.layout.activity_jodi_digit)
        binding.jodiDigit=viewmodel
        binding.lifecycleOwner=this

        viewmodel.fetchData(this)
    }
    override fun onPause() {
        super.onPause()
        finish()
    }
}