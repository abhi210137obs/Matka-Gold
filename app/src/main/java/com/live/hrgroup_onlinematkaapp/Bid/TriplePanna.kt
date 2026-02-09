package com.live.hrgroup_onlinematkaapp.Bid

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.bidviewmodel.TriplePannaViewmodel
import com.live.hrgroup_onlinematkaapp.databinding.ActivityTriplePannaBinding

class TriplePanna : AppCompatActivity() {
    val viewmodel: TriplePannaViewmodel by viewModels()
    lateinit var binding: ActivityTriplePannaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= DataBindingUtil.setContentView(this, R.layout.activity_triple_panna)
        binding.triplePanna=viewmodel
        binding.lifecycleOwner=this

        viewmodel.fetchData(this)
    }
    override fun onPause() {
        super.onPause()
        finish()
    }
}