package com.live.hrgroup_onlinematkaapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.databinding.ActivityResultBinding
import com.live.hrgroup_onlinematkaapp.viewmodal.ResultViewModal

class ResultActivity : AppCompatActivity() {
    val viewmodel:ResultViewModal by viewModels()
    lateinit var binding:ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=DataBindingUtil.setContentView(this,R.layout.activity_result)
        binding.result=viewmodel
        binding.lifecycleOwner=this
        viewmodel.fetchData(this)
    }
}