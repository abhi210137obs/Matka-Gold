package com.live.hrgroup_onlinematkaapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.live.hrgroup_onlinematkaapp.ModelClass.PaymentSpinnerModel
import com.live.hrgroup_onlinematkaapp.Payment.BankDetails
import com.live.hrgroup_onlinematkaapp.Payment.UPI
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import com.live.hrgroup_onlinematkaapp.databinding.FragmentWithdrawFundBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.WithdrawViewModal
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class WithdrawFundFragment : Fragment() {
    private lateinit var binding: FragmentWithdrawFundBinding
    val logicClass= LogicClass()
    val viewModel:WithdrawViewModal by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentWithdrawFundBinding.inflate(inflater, container, false)
        val root: View = binding.root
        val userId: Int = logicClass.userId(requireActivity())
        binding.withdraw=viewModel
        binding.lifecycleOwner=viewLifecycleOwner

        lifecycleScope.launch(){
            viewModel.populateSpinner(userId,requireContext())
        }
                return root
    }
}
