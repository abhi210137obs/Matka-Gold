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

class JodiViewmodel:ViewModel() {

    private val retrofitClass = RetrofitClass()
    private val logicClass= LogicClass()
    var amount:String?=null
    var sessionValue:Int?=null
    var openDigit:Int?=null
    var openPana:Int?=null
    var closeDigit:Int?=null
    var closePana:Int?=null
    var digit:String?=null
    var date= MutableLiveData<String>()
    var isProgressButtonEnabled = MutableLiveData<Boolean>(true)

    fun fetchData(context: Context){
        date.postValue("${logicClass.date()}" + " ${logicClass.time()}")
    }

    fun onProgress(view: View){

        if (digit.isNullOrEmpty()) {
            Toast.makeText(view.context, "please enter digit", Toast.LENGTH_SHORT).show()
            return
        }

        if (digit!!.length != 2) {
            Toast.makeText(view.context, "please enter a valid 2-digit value", Toast.LENGTH_SHORT).show()
            return
        }



        if (!digit.isNullOrEmpty() && digit !=null) {
            openDigit= digit!![0].toString().toInt()
            closeDigit= digit!![1].toString().toInt()
        }

        if (openDigit==null || closeDigit ==null)
        {
            Toast.makeText(view.context, "please enter digit", Toast.LENGTH_SHORT).show()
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
                                      val intent= Intent(context, GameActivity::class.java)
                                      context.startActivity(intent)
                                      Toast.makeText(context,result,Toast.LENGTH_SHORT).show()
                                  },
                                  onError = {result ->
                                      isProgressButtonEnabled.postValue(true)

                                      Toast.makeText(context,result,Toast.LENGTH_SHORT).show()
                                  })
    }

}