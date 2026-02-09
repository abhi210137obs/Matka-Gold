package com.live.hrgroup_onlinematkaapp.ui

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.live.hrgroup_onlinematkaapp.API.ApiService
import com.live.hrgroup_onlinematkaapp.API.RetrofitClient
import com.live.hrgroup_onlinematkaapp.Adapter.WinHistoryAdapter
import com.live.hrgroup_onlinematkaapp.ModelClass.WinHistoryModel
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.databinding.FragmentWinHistoryBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.WinningViewModal
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class WinHistoryFragment : Fragment() {
    private lateinit var binding: FragmentWinHistoryBinding
    val viewModel:WinningViewModal by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentWinHistoryBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.winHistory=viewModel
        binding.lifecycleOwner=viewLifecycleOwner

        lifecycleScope.launch {
            viewModel.fetchData(requireContext())
        }

        return root
    }

}
