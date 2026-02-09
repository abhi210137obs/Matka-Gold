package com.live.hrgroup_onlinematkaapp.Bid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.bidviewmodel.DoublePannaViewmodel
import com.live.hrgroup_onlinematkaapp.bidviewmodel.HalfSangamViewmodel
import com.live.hrgroup_onlinematkaapp.databinding.ActivityDoublePannaBinding
import com.live.hrgroup_onlinematkaapp.databinding.ActivityHalfSangamBinding

class HalfSangam : AppCompatActivity() {
    val viewmodel: HalfSangamViewmodel by viewModels()
    lateinit var binding: ActivityHalfSangamBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= DataBindingUtil.setContentView(this, R.layout.activity_half_sangam)
        binding.halfSangam=viewmodel
        binding.lifecycleOwner=this

        viewmodel.fetchData(this)
    }
    override fun onPause() {
        super.onPause()
        finish()
    }
}