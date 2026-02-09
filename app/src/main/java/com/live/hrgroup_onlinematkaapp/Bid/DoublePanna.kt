package com.live.hrgroup_onlinematkaapp.Bid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.bidviewmodel.DoublePannaViewmodel
import com.live.hrgroup_onlinematkaapp.databinding.ActivityDoublePannaBinding

class DoublePanna : AppCompatActivity() {
    val viewmodel:DoublePannaViewmodel by viewModels()
    lateinit var binding:ActivityDoublePannaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=DataBindingUtil.setContentView(this,R.layout.activity_double_panna)
        binding.doublePana=viewmodel
        binding.lifecycleOwner=this

        viewmodel.fetchData(this)
    }

    override fun onPause() {
        super.onPause()
        finish()
    }
}