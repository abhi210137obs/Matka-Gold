package com.live.hrgroup_onlinematkaapp.bidviewmodel

import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import com.live.hrgroup_onlinematkaapp.ui.home.GameActivity
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class FullSangamViewmodel:ViewModel() {


    private val retrofitClass = RetrofitClass()
    private val logicClass= LogicClass()
    var amount:String?=null
    var sessionValue:Int?=null
    var openDigit:Int?=null
    var openPana:Int?=null
    var closeDigit:Int?=null
    var closePana:Int?=null
    var digit:String?=null
    var digit2:String?=null
    var date= MutableLiveData<String>()
    var radio1checked= MutableLiveData<Boolean>()
    var radio2checked= MutableLiveData<Boolean>()
    var isProgressButtonEnabled = MutableLiveData<Boolean>(true)

    var radio1Enabled: MutableLiveData<Boolean> = MutableLiveData()

    fun fetchData(context: Context){
        date.postValue("${logicClass.date()}" + " ${logicClass.time()}")


    }

    fun onProgress(view: View){

        if (!digit.isNullOrEmpty() && digit !=null && !digit2.isNullOrEmpty() && digit2 !=null) {
            openPana =digit?.toInt()
            closePana =digit2?.toInt()
        }

        if (openPana==null || closePana ==null)
        {
            Toast.makeText(view.context, "please enter digit", Toast.LENGTH_SHORT).show()
//            Toast.makeText(context,sessionValue.toString(),Toast.LENGTH_SHORT).show()
//            Toast.makeText(context,digit.toString(),Toast.LENGTH_SHORT).show()
        }
        else if (amount.isNullOrEmpty()){
            Toast.makeText(view.context, "please enter amount", Toast.LENGTH_SHORT).show()

        }
        else if (amount.toString().toInt() < 10){
            Toast.makeText(view.context, "minimum amount should be 10", Toast.LENGTH_SHORT).show()

        }
        else{
            isProgressButtonEnabled.postValue(true)
            retrofitClass.fetchDataAndHandleResponse(logicClass.userId(view.context),
                                                     onResponse = {result ->
                                                         if (result.toInt() < 10){
                                                             Toast.makeText(view.context, "Insufficient balance", Toast.LENGTH_SHORT).show()
                                                         }
                                                         else{
                                                             bid(view.context)
                                                         }
                                                     },
                                                     onError = {})
        }
    }
    fun bid(context: Context) {
        retrofitClass.fetchGetBid(logicClass.userId(context), logicClass.gameId(context), logicClass.gameType(context), 0, openPana, openDigit, closePana, closeDigit, amount!!.toInt(),
                                  onResponse = {result ->
                                      isProgressButtonEnabled.postValue(true)
                                      Toast.makeText(context, result, Toast.LENGTH_SHORT).show()
                                      val intent= Intent(context, GameActivity::class.java)
                                      context.startActivity(intent)
                                  },
                                  onError = {result ->
                                      isProgressButtonEnabled.postValue(true)
                                      Toast.makeText(context, result, Toast.LENGTH_SHORT).show()
                                  }
        )


    }
}