package com.live.hrgroup_onlinematkaapp.Payment

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.live.hrgroup_onlinematkaapp.API.ApiService
import com.live.hrgroup_onlinematkaapp.API.RetrofitClient
import com.live.hrgroup_onlinematkaapp.ModelClass.AccountRequestModel
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.databinding.ActivityBankDetailsBinding
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class BankDetails : AppCompatActivity() {
    private lateinit var binding: ActivityBankDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBankDetailsBinding.inflate(layoutInflater)
        val view: View = binding.root
        setContentView(view)

        val sh = getSharedPreferences("MySharedPref", MODE_PRIVATE)
        val userId = sh.getInt("id", 0)
        binding.btnRequest.setOnClickListener {
            lifecycleScope.launch {
                setBankDetails(
                    userId,
                    "Bank Account",
                    binding.tiHolderName1.text.toString(),
                    binding.tiBankName.text.toString(),
                    binding.tiAccountNumber.text.toString(),
                    binding.IfscCode.text.toString(),
                    binding.tiBranchAddress.text.toString()
                )
            }

        }
    }
    private fun setBankDetails(user_id: Int,acc_type:String,tiHolderName:String,tiBankName:String,tiAccountNumber:String,IfscCode:String,tiBranchAddress:String) {
      val apiService=RetrofitClient.getInstance().create(ApiService::class.java)

        val call = apiService.setBankDetails(user_id,"Bank Account",tiHolderName,tiBankName,tiAccountNumber,IfscCode,tiBranchAddress)

        call.enqueue(object : Callback<AccountRequestModel> {
            override fun onResponse(call: Call<AccountRequestModel>, response: Response<AccountRequestModel>) {
                if (response.isSuccessful) {
                    val data = response.body()
                    Toast.makeText(this@BankDetails, data?.message, Toast.LENGTH_SHORT).show()
//                    binding.tiBankName.text=data?.data?.tiBankName
//                    binding.tiHolderName.setText(data?.data?.tiHolderName)
//                    binding.tiBankName.setText(data?.data?.tiBankName)
//                    binding.tiAccountNumber.setText(data?.data?.tiAccountNumber)
//                    binding.IfscCode.setText(data?.data?.IfscCode)
//                    binding.tiBranchAddress.setText(data?.data?.tiBranchAddress)
                } else {
                    // Handle unsuccessful request
                    Toast.makeText(this@BankDetails, "Something went wrong", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<AccountRequestModel>, t: Throwable) {
                // Handle failure
                Toast.makeText(this@BankDetails, t.toString(), Toast.LENGTH_SHORT).show()
            }
        })
    }



//    private fun showToast(message: String) {
//        Toast.makeText(this@BankDetails, message, Toast.LENGTH_SHORT).show()
//    }
}