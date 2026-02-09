package com.live.hrgroup_onlinematkaapp.ui


import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import com.live.hrgroup_onlinematkaapp.databinding.FragmentWalletBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.WalletViewModal
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import kotlinx.coroutines.launch


class WalletFragment : Fragment() {

    private lateinit var binding: FragmentWalletBinding
    val retrofitClass = RetrofitClass()
    val viewModel:WalletViewModal by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentWalletBinding.inflate(inflater, container, false)
        val root: View = binding.root

        binding.walletStatement=viewModel
        binding.lifecycleOwner=viewLifecycleOwner

        lifecycleScope.launch {
            viewModel.fetchData(LogicClass().userId(requireContext()),requireContext())
        }


//        binding.addPoint1.setOnClickListener {
//            Navigation.findNavController(it).navigate(R.id.nav_addFund)
//        }
//
//        binding.Withdraw.setOnClickListener {
//            Navigation.findNavController(it).navigate(R.id.nav_withDrawFund)
//        }


//        recyclerView = this.findViewById(R.id.WalletStatementRC)

//        retrofitClass.getUserPointWallet(userId, binding.txPoint, requireContext())



        return root
    }


}
