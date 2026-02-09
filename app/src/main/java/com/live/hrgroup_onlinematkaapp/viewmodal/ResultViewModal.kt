package com.live.hrgroup_onlinematkaapp.viewmodal

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.Adapter.ResultAdapter
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass

class ResultViewModal:ViewModel() {
    val retrofitClass=RetrofitClass()
    val logicClass=LogicClass()
    var adapter=MutableLiveData<ResultAdapter>()
    var gameName:String?=null

    fun fetchData(context: Context){
        gameName=logicClass.gameName(context)
        retrofitClass.fetchResult(logicClass.gameId(context),
                                  onResponse = {result ->
                                      if (result.data !=null){
                                          val resultAdapter=ResultAdapter(context,result.data)
                                          adapter.postValue(resultAdapter)
                                      }

                                  },
                                  onError = {})
    }
}