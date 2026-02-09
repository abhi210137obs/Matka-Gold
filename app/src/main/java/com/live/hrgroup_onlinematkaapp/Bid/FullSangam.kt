package com.live.hrgroup_onlinematkaapp.Bid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.bidviewmodel.DoublePannaViewmodel
import com.live.hrgroup_onlinematkaapp.bidviewmodel.FullSangamViewmodel
import com.live.hrgroup_onlinematkaapp.databinding.ActivityDoublePannaBinding
import com.live.hrgroup_onlinematkaapp.databinding.ActivityFullSangamBinding

class FullSangam : AppCompatActivity() {
    val viewmodel: FullSangamViewmodel by viewModels()
    lateinit var binding: ActivityFullSangamBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= DataBindingUtil.setContentView(this, R.layout.activity_full_sangam)
        binding.fullSangam=viewmodel
        binding.lifecycleOwner=this

        viewmodel.fetchData(this)
    }
    override fun onPause() {
        super.onPause()
        finish()
    }
}