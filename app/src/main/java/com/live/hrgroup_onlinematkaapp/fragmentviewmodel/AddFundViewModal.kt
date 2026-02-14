package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
//import com.cashfree.subscription.coresdk.channel.CFCheckoutResponseCallback
//import com.cashfree.subscription.coresdk.models.CFErrorResponse
//import com.cashfree.subscription.coresdk.models.CFSubscriptionPayment
//import com.cashfree.subscription.coresdk.models.CFSubscriptionResponse
//import com.cashfree.subscription.coresdk.services.CFSubscriptionPaymentService
import com.live.hrgroup_onlinematkaapp.Payment.EasyUPIPayment1
import kotlinx.coroutines.launch


class AddFundViewModal(private val context: Context):ViewModel() {

    var amount:String?=null


//    val checkoutObject = CFSubscriptionPayment("paymentLink")

    fun clickAdd(view: View){

        if (amount != null) {
            viewModelScope.launch {
                val minPoint = 200
                // Convert fund and minPoint to integers for comparison
                val fundInt = amount.toString().toInt()
                // Compare the entered fund with the minimum required fund
                if (fundInt < 0) {
                    Toast.makeText(view.context, "Add Point Minimum $minPoint", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    val sh=view.context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE).edit()
                    sh.putInt("tamount",fundInt)
                    sh.apply()
                    val intent = Intent(view.context, EasyUPIPayment1::class.java)
//                    intent.putExtra("tAmt", amount)
                    startActivity(view.context, intent, null)
                }
            }
        } else {
            Toast.makeText(view.context, "Please enter an amount", Toast.LENGTH_SHORT).show()
        }
    }


    fun fiveHundred(view: View){
        val intent = Intent(view.context, EasyUPIPayment1::class.java)
        intent.putExtra("tAmt", 500)
        startActivity(view.context,intent,null)
    }
    fun oneK(view: View){
        val intent = Intent(view.context, EasyUPIPayment1::class.java)
        intent.putExtra("tAmt", 1000)
        startActivity(view.context,intent,null)
    }
    fun twoK(view: View){
        val intent = Intent(view.context, EasyUPIPayment1::class.java)
        intent.putExtra("tAmt", 2000)
        startActivity(view.context,intent,null)
    }
    fun fiveK(view: View){
        val intent = Intent(view.context, EasyUPIPayment1::class.java)
        intent.putExtra("tAmt", 5000)
        startActivity(view.context,intent,null)
    }
    fun tenK(view: View){
        val intent = Intent(view.context, EasyUPIPayment1::class.java)
        intent.putExtra("tAmt", 10000)
        startActivity(view.context,intent,null)
    }



    private fun handlePaymentClick() {
//        binding.btnMakePayment.setOnClickListener {
//            val paymentLink = binding.tiePaymentUrl.text.toString()
//            if (paymentLink.isEmpty().not()) openWebPaymentFlow(paymentLink)
////            else showToast("Payment Link can't be empty")
//        }
    }

//    private fun openWebPaymentFlow(url: String) {
//        CFSubscriptionPaymentService.doPayment(context, CFSubscriptionPayment("https://cfre.in/gjxrigv"))
//    }
//
//    private fun addPaymentCallback() {
//        CFSubscriptionPaymentService.setCheckoutCallback(object : CFCheckoutResponseCallback
//            {
//
//            override fun onPaymentCancelled(error: CFErrorResponse) {
//                TODO("Not yet implemented")
//            }
//
//            override fun onPaymentVerify(response: CFSubscriptionResponse) {
//                TODO("Not yet implemented")
//            }
//
//        })
//    }

    private fun showToast(context: Context,message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

}