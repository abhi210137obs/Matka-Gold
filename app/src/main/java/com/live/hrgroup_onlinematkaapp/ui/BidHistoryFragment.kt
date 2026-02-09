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

import com.live.hrgroup_onlinematkaapp.databinding.FragmentBidHistoryBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.BidHistoryViewModal
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import kotlinx.coroutines.launch


class BidHistoryFragment : Fragment() {
    private lateinit var binding: FragmentBidHistoryBinding
    val viewModal:BidHistoryViewModal by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            viewModal.fetchBidHistory(LogicClass().userId(requireContext()))
        }

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentBidHistoryBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.bidHistory=viewModal
        binding.lifecycleOwner=viewLifecycleOwner


        return root
    }

}
