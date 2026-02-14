//package com.live.hrgroup_onlinematkaapp.Payment
//
//import android.content.Context
//import androidx.appcompat.app.AppCompatActivity
//import android.os.Bundle
//import android.util.Log
//import android.widget.Button
//import android.widget.ImageView
//import android.widget.TextView
//import android.widget.Toast
//import com.live.hrgroup_onlinematkaapp.API.ApiService
//import com.live.hrgroup_onlinematkaapp.ModelClass.AddFundModel
//import com.live.hrgroup_onlinematkaapp.R
//import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
////import dev.shreyaspatil.easyupipayment.EasyUpiPayment
////import dev.shreyaspatil.easyupipayment.listener.PaymentStatusListener
////import dev.shreyaspatil.easyupipayment.model.PaymentApp
////import dev.shreyaspatil.easyupipayment.model.TransactionDetails
////import dev.shreyaspatil.easyupipayment.model.TransactionStatus
//import retrofit2.Call
//import retrofit2.Callback
//import retrofit2.Response
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//
//class EasyUPIPayment : AppCompatActivity(), PaymentStatusListener {
//
//    private lateinit var imageView: ImageView
//    private lateinit var statusView: TextView
//    private lateinit var payButton: Button
//    val retrofitClass = RetrofitClass()
//    private var tAmount: String = ""
//    private var upiId: String=""
//    private var upiName: String=""
//    private var userId: Int = 0
//    private val transactionId: String = "TID" + System.currentTimeMillis()
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_easy_upipayment)
//        val sh = getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
//        userId = sh.getInt("id", 0)
//
//        val sh2 = getSharedPreferences("MySharedPref2", Context.MODE_PRIVATE)
//        upiName=sh2.getString("upiName","").toString()
////        upiId=sh2.getString("upiID","").toString()
//        upiId="6388349200@paytm"
//        val intent = intent
//        val tAmt = intent.getIntExtra("tAmt", 0)
//        tAmount = String.format("%d.00", tAmt)
//
//        imageView = findViewById(R.id.imageView2)
//        statusView = findViewById(R.id.textView_status)
//
//        val transactionId = "TID" + System.currentTimeMillis()
//        val transactionRefId = transactionId
//        if (isValidUpiId(upiId)) {
//            // Proceed with payment
////            val easyUpiPayment = EasyUpiPayment.Builder(this)
////                .with(paymentApp = PaymentApp.ALL)
////                .setPayeeVpa(upiId)
////            .setPayeeName("Abhishek Singh")
////            .setTransactionId(transactionId)
////            .setTransactionRefId(transactionRefId)
////            .setPayeeMerchantCode("1234567")
////            .setDescription("Matkaa Gold")
////            .setAmount(tAmount)
////                .build()
////
////            easyUpiPayment.setPaymentStatusListener(this)
////            easyUpiPayment.startPayment()
//        } else {
//            // Handle invalid UPI ID
//            Toast.makeText(this, "Invalid UPI ID", Toast.LENGTH_SHORT).show()
//        }
//
////        val easyUpiPayment = EasyUpiPayment.Builder(this)
////            .with(paymentApp = PaymentApp.ALL)
////            .setPayeeVpa("shyamtradingcompany.97104198@hdfcbank")
////            .setPayeeName(upiName)
////            .setTransactionId(transactionId)
////            .setTransactionRefId(transactionRefId)
////            .setPayeeMerchantCode("1234567")
////            .setDescription("Matkaa Gold")
////            .setAmount(tAmount)
////            .build()
////
////        easyUpiPayment.setPaymentStatusListener(this)
////        easyUpiPayment.startPayment()
//    }
//
//
////    override fun onTransactionCompleted(transactionDetails: TransactionDetails) {
////        Log.d("TransactionDetails", transactionDetails.toString())
////        statusView.text = transactionDetails.toString()
////
////        when (transactionDetails.transactionStatus) {
////            TransactionStatus.SUBMITTED -> onTransactionSubmitted()
////            TransactionStatus.SUCCESS -> onTransactionSuccess()
////            TransactionStatus.FAILURE -> onTransactionFailed()
////        }
////    }
//
//    override fun onTransactionCancelled() {
//        // Handle transaction cancellation here
//        Toast.makeText(this, "Transaction Cancelled", Toast.LENGTH_SHORT).show()
//        // You can add further handling logic if needed
//    }
//
//    private fun onTransactionSuccess() {
//        Toast.makeText(this, "Success", Toast.LENGTH_SHORT).show()
////        imageView.setImageResource(R.drawable.ic_success)
//        addFund()
//    }
//
//    private fun onTransactionSubmitted() {
//        Toast.makeText(this, "Pending | Try Again", Toast.LENGTH_SHORT).show()
////        imageView.setImageResource(R.drawable.pedding)
//    }
//
//    private fun onTransactionFailed() {
//        Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
////        imageView.setImageResource(R.drawable.ic_failed)
//    }
//
//
//    private fun addFund() {
//        val retrofit = Retrofit.Builder()
//            .baseUrl("https://matkaagold.com/api/")
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//
//        val tAmount2 = tAmount.toFloat()
//
//        val apiService = retrofit.create(ApiService::class.java)
//        val call = apiService.addFund(transactionId, tAmount2, userId)
//
//        call.enqueue(object : Callback<AddFundModel> {
//            override fun onResponse(call: Call<AddFundModel?>, response: Response<AddFundModel?>) {
//                if (response.isSuccessful) {
//
//                    val data = response.body()
//                    Toast.makeText(this@EasyUPIPayment, data?.message.toString(), Toast.LENGTH_SHORT).show()
//                    onBackPressedDispatcher.onBackPressed()
//
//                } else {
//                    // Handle unsuccessful response
//                    Toast.makeText(this@EasyUPIPayment, "Something went wrong", Toast.LENGTH_SHORT).show()
//                }
//            }
//
//            override fun onFailure(call: Call<AddFundModel?>, t: Throwable) {
//                // Handle failure
//                Toast.makeText(this@EasyUPIPayment, t.toString(), Toast.LENGTH_SHORT).show()
//            }
//        })
//    }
//
//    // Validate UPI ID before proceeding
////    if (isValidUpiId(upiId)) {
////        // Proceed with payment
////        val easyUpiPayment = EasyUpiPayment.Builder(this)
////            .with(paymentApp = PaymentApp.ALL)
////            .setPayeeVpa(upiId)
////            // Other configurations...
////            .build()
////
////        easyUpiPayment.setPaymentStatusListener(this)
////        easyUpiPayment.startPayment()
////    } else {
////        // Handle invalid UPI ID
////        Toast.makeText(this, "Invalid UPI ID", Toast.LENGTH_SHORT).show()
////    }
//
//    // Function to validate UPI ID
//    private fun isValidUpiId(upiId: String): Boolean {
//        // Add your validation logic here
//        // For example, check if it contains '@' symbol and other required characters
//        return upiId.contains('@') && upiId.length >= 5 // Example validation
//    }
//
//
//}