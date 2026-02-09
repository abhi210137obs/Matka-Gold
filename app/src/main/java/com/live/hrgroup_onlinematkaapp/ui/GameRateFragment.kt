package com.live.hrgroup_onlinematkaapp.ui

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.live.hrgroup_onlinematkaapp.API.ApiService
import com.live.hrgroup_onlinematkaapp.API.RetrofitClient
import com.live.hrgroup_onlinematkaapp.Adapter.RateAdapter
import com.live.hrgroup_onlinematkaapp.ModelClass.GameRate
import com.live.hrgroup_onlinematkaapp.databinding.FragmentGameRateBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.GameRateViewModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GameRateFragment : Fragment() {
    private lateinit var binding: FragmentGameRateBinding
    val viewModel:GameRateViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentGameRateBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.gameRate=viewModel
        binding.lifecycleOwner=viewLifecycleOwner
        viewModel.fetchData()


        return root
    }



}
