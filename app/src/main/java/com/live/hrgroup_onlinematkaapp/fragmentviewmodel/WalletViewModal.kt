package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import android.content.Context
import android.view.View
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.live.hrgroup_onlinematkaapp.Adapter.WalletAdapter
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass

class WalletViewModal : ViewModel() {
    private val retrofitClass = RetrofitClass()
    var adapter = MutableLiveData<WalletAdapter>()
    var pointavail = MutableLiveData<String>()
    var openTime = MutableLiveData<String>()
    var closeTime = MutableLiveData<String>()
    var minWithdraw = MutableLiveData<String>()

    fun waddPoint(view: View) {
        Navigation.findNavController(view).navigate(R.id.nav_addFund)
    }

    fun withdraw(view: View) {
//        Navigation.findNavController(view).navigateUp()
//        Navigation.findNavController(view).popBackStack()
        Navigation.findNavController(view).navigate(R.id.nav_withDrawFund)




    }

    fun fetchData(userId: Int, context: Context) {
        retrofitClass.fetchWalletTransactions(userId,
                                              onResponse = { result ->
                                                  val adapter = WalletAdapter(result)
                                                  this.adapter.postValue(adapter)
                                              },
                                              onError = {

                                              })

        retrofitClass.fetchDataAndHandleResponse(userId,
                                                 onResponse = { result ->
                                                     pointavail.value = result
                                                 },
                                                 onError = {

                                                 })

        retrofitClass.fetchDataSetting(
            onResponse = { result ->
                openTime.value ="Withdraw Open time is "+ LogicClass().timeFormatting(result.withdrawOpenTime)
                closeTime.value = "Withdraw Close time is "+ LogicClass().timeFormatting(result.withdrawCloseTime)
                minWithdraw.value = "Minimum withdraw Points are "+result.minWithdraw.toString()
            },
            onError = {

            }
        )
    }
}
