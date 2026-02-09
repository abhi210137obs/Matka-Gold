package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.Adapter.BidHistoryAdapter
import com.live.hrgroup_onlinematkaapp.ModelClass.BidHistoryModel
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass

class BidHistoryViewModal:ViewModel() {
    val retrofitClass=RetrofitClass()
    var bidAdapter=MutableLiveData<BidHistoryAdapter>()

    fun fetchBidHistory(userId: Int) {
        retrofitClass.fetchBidHistory(userId,
                                      onResponse = {result ->
                                          val adapter=BidHistoryAdapter(result)
                                          bidAdapter.postValue(adapter)
                                      },
                                      onError = {

                                      })
        retrofitClass.fetchDataSetting(
            onResponse = { result ->
                val upi =result.upiId
                val upiName= result.upiName

            }
            ,onError = {

            })

    }
}