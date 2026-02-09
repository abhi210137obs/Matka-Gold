package com.live.hrgroup_onlinematkaapp.fragmentviewmodel

import android.content.Context
import android.content.SharedPreferences
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.live.hrgroup_onlinematkaapp.ModelClass.UserProfileResponse
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProfileViewModal:ViewModel() {
    val retrofitClass=RetrofitClass()
    var pname=MutableLiveData<String> ()
    var pemail=MutableLiveData<String>()
    var pmobile=MutableLiveData<String>()

    fun setUserDetail(userId: Int,context: Context) {
        viewModelScope.launch {
            val userData = retrofitClass.getProfileData(userId)
            pemail.value = userData?.email
            pname .value= userData?.name
            pmobile.value = userData?.contact
            val sharedPreferences = context.getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE)
            val myEdit = sharedPreferences?.edit()
            myEdit?.putString("name", userData?.name)
            myEdit?.apply()
        }

    }

    fun editOnClick(view: View){

        showBottomSheetDialog(LogicClass().userId(view.context),view.context)
    }


    private fun showBottomSheetDialog(userId: Int,context: Context) {
        val bottomSheetDialog = BottomSheetDialog(context)
        val bottomSheetView = LayoutInflater.from(context).inflate(R.layout.enter_user_profile_detail, null)
        bottomSheetDialog.setContentView(bottomSheetView)

        val editTextName = bottomSheetView.findViewById<EditText>(R.id.upName)
        val editTextEmail = bottomSheetView.findViewById<EditText>(R.id.upEmail)
        val editTextContact = bottomSheetView.findViewById<EditText>(R.id.upMobile)
        val btnUpdateProfile = bottomSheetView.findViewById<Button>(R.id.btnUpdate)

        // Set up your bottom sheet dialog interactions
        btnUpdateProfile.setOnClickListener {
            val name = editTextName.text.toString()
            val email = editTextEmail.text.toString()
            val contact = editTextContact.text.toString()
            updateProfile(userId, name, email, contact)
            // Call your updateProfile function with the entered details
            // Update the profile with the entered details
            // Make sure to handle validations before calling the updateProfile function

            // Dismiss the bottom sheet dialog after updating
            bottomSheetDialog.dismiss()
        }

        bottomSheetDialog.show()
    }

    private fun updateProfile(user_id: Int, name: String, email: String, contact: String) {
        val apiService = retrofitClass.apiService()
        val call = apiService.updateProfile(user_id, name, email, contact)

        call.enqueue(object : Callback<UserProfileResponse> {
            override fun onResponse(
                call: Call<UserProfileResponse>,
                response: Response<UserProfileResponse>
            ) {
                if (response.isSuccessful) {
                    val data = response.body()
//                    Toast.makeText(requireActivity(), data?.message, Toast.LENGTH_SHORT).show()
                } else {
//                    Toast.makeText(requireActivity(), "Something went wrong", Toast.LENGTH_SHORT) .show()
                }
            }

            override fun onFailure(call: Call<UserProfileResponse>, t: Throwable) {
//                Toast.makeText(requireActivity(), t.toString(), Toast.LENGTH_SHORT).show()
            }
        })
    }


}