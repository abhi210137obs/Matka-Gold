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

class HalfSangamViewmodel: ViewModel() {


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

        retrofitClass.fetchGameData(onResponse = { result ->
            val position= LogicClass().gamePosition(context)
            val ftime: LocalTime = LocalTime.of(0, 0, 0)
            val t = ftime.toString()
            val gtime = LocalTime.now()
            val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            val time = gtime.format(formatter)
            val open = result[position].openTime
            if (time.isNotEmpty()) {
                radio1Enabled.postValue(time > t && time < open)
                radio1checked.postValue(time > t && time < open)
                if (!(time > t && time < open))
                {
                    radio2checked.postValue(true)
                }
            }

        }, onError = { errorMessage ->
        })
    }

    fun onRadioChanged(selectedIndex: Int) {
        // Perform actions based on the selected index
        when (selectedIndex) {
            0 -> {
                // First radio button is selected
//                radio1Enabled.value = true
//                radioSelect.value = true
                sessionValue=1
                // You can set sessionValue or other values accordingly
            }
            1 -> {
                // Second radio button is selected
//                radio1Enabled.value = false
//                radioSelect.value = false
                sessionValue=0
                // You can set sessionValue or other values accordingly
            }
        }
    }

    fun onProgress(view: View){

        if (!digit.isNullOrEmpty() && digit !=null) {
            if (sessionValue == 1) {
                openDigit = digit?.toInt()
                closePana =digit2?.toInt()
                closeDigit = null
                openPana = null

            } else if (sessionValue == 0) {
                closeDigit = digit?.toInt()
                openPana = digit2?.toInt()
                openDigit = null
                closePana = null
            }
        }
        if (sessionValue==null){
            Toast.makeText(view.context, "please choose session", Toast.LENGTH_SHORT).show()
        }
        else if ((openPana==null || closeDigit ==null )&& (openDigit==null || closePana==null))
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
        retrofitClass.fetchGetBid(logicClass.userId(context), logicClass.gameId(context), logicClass.gameType(context), sessionValue, openPana, openDigit, closePana, closeDigit, amount!!.toInt(),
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