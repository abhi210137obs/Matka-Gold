package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.Adapter.RateAdapter
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass

class GameRateViewModel:ViewModel() {
    val retrofitClass=RetrofitClass()
    var gameAdapter=MutableLiveData<RateAdapter>()

    fun fetchData(){
        retrofitClass.fetchGetRate(
            onResponse = {result ->
                         val adapter=RateAdapter(result)
                gameAdapter.postValue(adapter)

            },
            onError = {

            }
        )
    }
}