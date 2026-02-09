package com.live.hrgroup_onlinematkaapp.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.live.hrgroup_onlinematkaapp.databinding.FragmentAddFundBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.AddFundViewModal


class AddFundFragment : Fragment() {
    private lateinit var binding: FragmentAddFundBinding
    val viewModel:AddFundViewModal by viewModels()



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddFundBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.addFund=viewModel
        binding.lifecycleOwner =viewLifecycleOwner


        return root
    }


}