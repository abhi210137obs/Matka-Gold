//package com.live.hrgroup_onlinematkaapp.Payment;
//
//import android.os.Bundle;
//import android.util.Log;
//import android.widget.ImageView;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.live.hrgroup_onlinematkaapp.API.ApiService;
//import com.live.hrgroup_onlinematkaapp.ModelClass.AddFundModel;
//import com.live.hrgroup_onlinematkaapp.ModelClass.SettingModel;
//import com.live.hrgroup_onlinematkaapp.R;
//import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass;
//import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass;
////import com.shreyaspatil.EasyUpiPayment.EasyUpiPayment;
////import com.shreyaspatil.EasyUpiPayment.listener.PaymentStatusListener;
////import com.shreyaspatil.EasyUpiPayment.model.TransactionDetails;
//
//import kotlin.Unit;
//import kotlin.jvm.functions.Function1;
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//import retrofit2.Retrofit;
//import retrofit2.converter.gson.GsonConverterFactory;
//
//public class EasyUPIPayment1 extends AppCompatActivity implements PaymentStatusListener {
//
//    private ImageView imageView;
//    private TextView statusView;
//    RetrofitClass retrofitClass;
//    private int userId; // Declare userId as a class-level variable
//    LogicClass logicClass;
//
//
//    String note = "";
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_easy_upipayment);
//        imageView = findViewById(R.id.imageView2);
//        statusView = findViewById(R.id.textView_status);
//        logicClass =new LogicClass ();
////        SharedPreferences sh = getSharedPreferences("MySharedPref", Context.MODE_PRIVATE);
////        userId = sh.getInt("id", 0); // Initialize userId here
////
////        SharedPreferences sh2 = getSharedPreferences("MySharedPref2", Context.MODE_PRIVATE);
////        String upiName = sh2.getString("upiName", "");
////        String upiId = sh2.getString("upiID", "");
//
////        tAmount = String.valueOf(getIntent().getIntExtra("tAmt", 0));
//        retrofitClass=new RetrofitClass ();
//
//        retrofitClass.fetchDataSetting(
//                new Function1 <SettingModel.Data, Unit> () {
//                    @Override
//                    public Unit invoke(SettingModel.Data result) {
//                        String upi = result.getUpiId();
//                        String upiName = result.getUpiName();
//                        int amount=logicClass.amount (EasyUPIPayment1.this);
//
//                        if (!upi.isEmpty () && upiName != null){
//                            payment(String.valueOf (amount), upi, upiName);
//                        }
//                        // Proceed with the retrieved values
//                        return null; // Kotlin Unit equivalent
//                    }
//                },
//                new Function1<String, Unit>() {
//                    @Override
//                    public Unit invoke(String error) {
//                        // Handle error
//                        return null; // Kotlin Unit equivalent
//                    }
//                }
//        );
//
//
//
//
////        payment ();
//
//    }
//
//    void payment(String tAmount, String upi, String upiName){
//        // Ensure tAmount is in decimal format
//        String formattedAmount = String.format("%.2f", Float.parseFloat(tAmount));
//        Toast.makeText(this, formattedAmount, Toast.LENGTH_SHORT).show();
//
//
//        String transactionId = "TID" + System.currentTimeMillis();
//        String transactionRefId = transactionId;
//        note = transactionId;
//        final EasyUpiPayment easyUpiPayment = new EasyUpiPayment.Builder()
//                .with(this)
//                .setPayeeVpa(upi)
//                .setPayeeName(upiName)
//                .setTransactionId(transactionId)
//                .setTransactionRefId(transactionRefId)
//                .setDescription("Matkaa Gold")
//                .setAmount(formattedAmount)  // Use the formatted amount
//                .build();
//
//        easyUpiPayment.setPaymentStatusListener(this);
//        easyUpiPayment.startPayment();
//    }
//
//
//    @Override
//    public void onTransactionCompleted(TransactionDetails transactionDetails) {
//        // Transaction Completed
//        Log.d("TransactionDetails", transactionDetails.toString());
//        statusView.setText(transactionDetails.toString());
//    }
//
//    @Override
//    public void onTransactionSuccess() {
//        Toast.makeText(this, "Success", Toast.LENGTH_SHORT).show();
////        imageView.setImageResource(R.drawable.scc);
//        addFund();
//        // Close the activity after successful payment
//    }
//
//    @Override
//    public void onTransactionSubmitted() {
//        Toast.makeText(this, "Pending | Try Again", Toast.LENGTH_SHORT).show();
////        imageView.setImageResource(R.drawable.peding);
//        // Close the activity after payment submission
//    }
//
//    @Override
//    public void onTransactionFailed() {
//        Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show();
////        imageView.setImageResource(R.drawable.fail);
//        // Close the activity after payment failure
//    }
//
//    @Override
//    public void onTransactionCancelled() {
//        Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show();
////        imageView.setImageResource(R.drawable.cancel);
//        // Close the activity after payment cancellation
//    }
//
//    private void addFund() {
//        int tAmount=logicClass.amount (EasyUPIPayment1.this);
//
//        // Assuming tAmount is declared and initialized properly
//        float amount = Float.parseFloat(String.valueOf (tAmount));
//
//        Retrofit retrofit = new Retrofit.Builder()
//                .baseUrl("https://matkaagold.com/api/")
//                .addConverterFactory(GsonConverterFactory.create())
//                .build();
//
//        ApiService apiService = retrofit.create(ApiService.class);
//
//        // Ensure the parameters passed to addFund() match the method signature in ApiService
//        Call<AddFundModel> call = apiService.addFund(note, amount, userId);
//
//        call.enqueue(new Callback<AddFundModel>() {
//            @Override
//            public void onResponse(@NonNull Call<AddFundModel> call, @NonNull Response<AddFundModel> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    Toast.makeText(EasyUPIPayment1.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(EasyUPIPayment1.this, "Something went wrong", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(@NonNull Call<AddFundModel> call, @NonNull Throwable t) {
//                Toast.makeText(EasyUPIPayment1.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }
//}
