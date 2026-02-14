package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import android.R
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.live.hrgroup_onlinematkaapp.ModelClass.PaymentSpinnerModel
import com.live.hrgroup_onlinematkaapp.Payment.BankDetails
import com.live.hrgroup_onlinematkaapp.Payment.UPI
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class WithdrawViewModal:ViewModel() {
    val retrofitClass=RetrofitClass()

    var selectedItem:String?=null
    var wamount:String?=null
    var spinnerAdapter=MutableLiveData<ArrayAdapter<String>>()

    fun bank(view:View){
        startActivity(view.context,Intent(view.context, BankDetails::class.java),null)
    }

    fun phonePay(view:View){
        startActivity(view.context,Intent(view.context, UPI::class.java),null)
    }

    fun googlePay(view:View){
        startActivity(view.context,Intent(view.context, UPI::class.java),null)
    }

    fun paytm(view:View){
        startActivity(view.context,Intent(view.context, UPI::class.java),null)
    }

    fun submit(view: View){

        if (!wamount.isNullOrEmpty()) {
            val amountValue = wamount!!.toInt()
            if (amountValue >= 500) {
                    sendData(LogicClass().userId(view.context), amountValue,view.context)
            } else {
                Toast.makeText(view.context, "Minimum Withdraw is .1000", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(view.context, "Please enter an amount", Toast.LENGTH_SHORT).show()
        }    }

    fun onItemSelected(parent: AdapterView<*>, position: Int) {
        selectedItem = parent.getItemAtPosition(position) as String
    }


    fun populateSpinner(user_id: Int,context: Context){
        setSpinner(user_id,
                   onResponse = { result ->
//                       val accTypeArray = result.map {
//                           when (it.acc_type.toUpperCase()) {
//                               "BANK ACCOUNT" -> "${it.acc_type} - ${it.bank_acc_no}"
//                               "UPI" -> "${it.acc_type} - ${it.upi_no}"
//                               else -> "Unknown Account Type"
//                           }
//                       }.toTypedArray()
//                       val adapter = ArrayAdapter(context, R.layout.simple_spinner_dropdown_item, accTypeArray)
//                        spinnerAdapter.postValue(adapter)
                   },
                   onError = {errorMessage->
                       Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                   })
    }


    fun sendData(user_id: Int, point: Int,context: Context) {
//        val selectedItem = binding.spinner.selectedItem
        if (selectedItem != null) {
            val item = selectedItem.toString()
            val extractedDigits = extractDigits(item)
            try {
                val parsedValue = extractedDigits.toLong()
                retrofitClass.setPointRequest(context, user_id, point, parsedValue.toInt())
            } catch (e: NumberFormatException) {
//                Toast.makeText(requireContext(), "Invalid numeric value", Toast.LENGTH_SHORT).show()
            }
        } else {
//            Toast.makeText(requireContext(), "No item selected", Toast.LENGTH_SHORT).show()
        }
    }

    fun extractDigits(input: String): String {
        val regex = Regex("[^0-9]") // Regex to match any character that is not a digit
        return regex.replace(input, "") // Replace non-digits with an empty string
    }



    private fun setSpinner(user_id: Int, onResponse:(List<PaymentSpinnerModel.Data>) ->Unit, onError:(String) ->Unit) {
        val apiService = retrofitClass.apiService()
        val retrofitData = apiService.getPaymentSpinner(user_id)

        retrofitData.enqueue(object : Callback<PaymentSpinnerModel> {
            override fun onResponse(call: Call<PaymentSpinnerModel>, response: Response<PaymentSpinnerModel>) {
                val walletModelHis: PaymentSpinnerModel? = response.body()
                val dataList: List<PaymentSpinnerModel.Data>? = walletModelHis?.data
                if (dataList != null && dataList.isNotEmpty()) {
                    onResponse(dataList)
                } else {
                    onError ("Data list is null or empty")
                }
            }
            override fun onFailure(call: Call<PaymentSpinnerModel?>, t: Throwable) {
                android.util.Log.d("WithdrawFragment", "onFailure ${t.message}")
            }
        })
    }

}