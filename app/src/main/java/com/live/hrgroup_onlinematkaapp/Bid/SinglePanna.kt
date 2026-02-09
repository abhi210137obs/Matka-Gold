package com.live.hrgroup_onlinematkaapp.Bid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.bidviewmodel.SinglePannaViewmodel
import com.live.hrgroup_onlinematkaapp.databinding.ActivitySinglePannaBinding

class SinglePanna : AppCompatActivity() {
    private val viewmodel: SinglePannaViewmodel by viewModels()
    lateinit var binding: ActivitySinglePannaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= DataBindingUtil.setContentView(this, R.layout.activity_single_panna)
        binding.singlePanna=viewmodel
        binding.lifecycleOwner=this

        viewmodel.fetchData(this)
    }
    override fun onPause() {
        super.onPause()
        finish()
    }
}