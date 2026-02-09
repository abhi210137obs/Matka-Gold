package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.Adapter.WinHistoryAdapter
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass

class WinningViewModal:ViewModel( ) {
    val retrofitClass=RetrofitClass()
    var winAdapter=MutableLiveData<WinHistoryAdapter>()

    fun fetchData(context: Context){
        retrofitClass.fetchWinHistory(LogicClass().userId(context),
                  onResponse = {result ->
                      val adapter=WinHistoryAdapter(context,result)
                      winAdapter.postValue(adapter)
                  },
                  onError = {

                  })

    }
}