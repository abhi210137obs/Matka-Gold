package com.live.hrgroup_onlinematkaapp.ui

import android.content.Context

import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope

import com.live.hrgroup_onlinematkaapp.databinding.FragmentProfileBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.ProfileViewModal
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding
    private val viewModel:ProfileViewModal by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.profile=viewModel
        binding.lifecycleOwner=viewLifecycleOwner

        lifecycleScope.launch {
            viewModel.setUserDetail(LogicClass().userId(requireContext()),requireContext())
        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding
    }

}