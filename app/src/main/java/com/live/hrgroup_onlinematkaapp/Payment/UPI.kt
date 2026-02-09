package com.live.hrgroup_onlinematkaapp.Payment

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.live.hrgroup_onlinematkaapp.API.ApiService
import com.live.hrgroup_onlinematkaapp.API.RetrofitClient
import com.live.hrgroup_onlinematkaapp.ModelClass.UpiRequestModel
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.databinding.ActivityUpiBinding
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class UPI : AppCompatActivity() {
    private lateinit var binding: ActivityUpiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpiBinding.inflate(layoutInflater)
        val view: View = binding.root
        setContentView(view)

        val sh = getSharedPreferences("MySharedPref", MODE_PRIVATE)
        val userId = sh.getInt("id", 0)

        binding.UPIbtnRequest.setOnClickListener {


            if (binding.upiname.text.isEmpty()){
                Toast.makeText(this@UPI, "Please enter Name", Toast.LENGTH_SHORT).show()
            }
            else if (binding.UPIID.text.isEmpty()){
                Toast.makeText(this@UPI, "Please enter UPI Id", Toast.LENGTH_SHORT).show()
            }
            else if (binding.UPINamber.text.isEmpty()){
                Toast.makeText(this@UPI, "Please enter Number ", Toast.LENGTH_SHORT).show()
            }
            else if (binding.UPITYPE.text.isEmpty()){
                Toast.makeText(this@UPI, "Please enter UPI Type", Toast.LENGTH_SHORT).show()
            }
            else if(binding.UPINamber.text.length !=10){
                Toast.makeText(this@UPI, "Please enter valid Number", Toast.LENGTH_SHORT).show()
            }
            else {
                lifecycleScope.launch(){
                    setUpiDetails(userId, "UPI", binding.upiname.text.toString(), binding.UPIID.text.toString(), binding.UPINamber.text.toString().toLong(), binding.UPITYPE.text.toString())
                }
            }
        }
    }

    private fun setUpiDetails(user_id: Int, acc_type: String, ACCNAME: String, UPIID: String, upiNumber:Long, UPITYPE: String) {
        val apiService= RetrofitClient.getInstance().create(ApiService::class.java)
        val call = apiService.setUPIDetails(user_id,acc_type, ACCNAME, UPIID, upiNumber, UPITYPE)

        call.enqueue(object : Callback<UpiRequestModel> {

            override fun onResponse(call: Call<UpiRequestModel>, response: Response<UpiRequestModel>) {
                if (response.isSuccessful) {

                    val data = response.body()
                    Toast.makeText(this@UPI, data?.message, Toast.LENGTH_SHORT).show()
//                    bining.ACCNAME.setText(data?.data?.username)
//                    binding.UPIID.setText(data?.data?.upiID)
//                    // Convert UPINO to String before setting it
//                    binding.UPINO.setText(data?.data?.upiNO.toString())
//                    binding.UPITYPE.setText(data?.data?.upiType)
                } else {
                    // Handle unsuccessful request
                    Toast.makeText(this@UPI, "Something went wrong", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<UpiRequestModel>, t: Throwable) {
                // Handle failure
                Toast.makeText(this@UPI, t.toString(), Toast.LENGTH_SHORT).show()
            }
        })
    }
}