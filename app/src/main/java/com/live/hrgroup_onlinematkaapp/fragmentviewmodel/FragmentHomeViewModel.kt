package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import android.content.Context
import android.content.Intent
import android.net.Uri

import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.Navigation
import com.live.hrgroup_onlinematkaapp.Adapter.HomeAdapter
import com.live.hrgroup_onlinematkaapp.Adapter.ViewPagerAdapter
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.Util.VibrationUtil
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import kotlinx.coroutines.launch


class FragmentHomeViewModel:ViewModel() {
    private val retrofitClass= RetrofitClass()
    var gameData = MutableLiveData<HomeAdapter>()
    var viewpageradapter = MutableLiveData<ViewPagerAdapter>()
    var toHide = MutableLiveData<Boolean>()




    fun hwhatsapp(view:View){
        whatsapp(view.context)
    }
    fun hcall(view:View){
        call(view.context)
    }
    fun hwithdraw(view:View){
        Navigation.findNavController(view).navigate(R.id.nav_withDrawFund)
        VibrationUtil.vibrate(view.context, 50)

    }
    fun hadd(view:View){
        Navigation.findNavController(view).navigate(R.id.nav_addFund)
        VibrationUtil.vibrate(view.context, 50)
    }

    fun fetchSliderData(context: Context) {
        viewModelScope.launch {
            retrofitClass.fetchSlider(
                onResponse = {result ->
                    val adapter=ViewPagerAdapter(context,result)
                    viewpageradapter.postValue(adapter)

                }, onError = {
                }
            )
            retrofitClass.fetchGameData(
                onResponse = { result ->
//                    Toast.makeText(context, "errorMessage", Toast.LENGTH_SHORT).show()

                    val adapter = HomeAdapter(context,result )
                    gameData.postValue(adapter)
                }, onError = { errorMessage ->
                    Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                })

            try {
                if (retrofitClass.hideView().equals(1)) {
                    toHide.postValue(false)
                }
                else{
                    toHide.postValue(true)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }













    private fun whatsapp(context: Context){
        viewModelScope.launch {
            try {
                val number = retrofitClass.getwhatsappNo(context).contact.toString()
                val intent = Intent(Intent.ACTION_VIEW)
                VibrationUtil.vibrate(context, 100)
                intent.data = Uri.parse("http://api.whatsapp.com/send?phone=+91$number")
                startActivity(context,intent,null)
            }catch (e:Exception){
                e.printStackTrace()
            }
        }
    }
    fun call(context: Context){
        viewModelScope.launch {
            try {
                val number = retrofitClass.getwhatsappNo(context).contact.toString()
                val i = Intent(Intent.ACTION_DIAL)
                val p = "tel:$number"
                i.data = Uri.parse(p)
                startActivity(context,i,null)
                VibrationUtil.vibrate(context, 100)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


}