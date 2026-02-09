package com.live.hrgroup_onlinematkaapp.ui

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.live.hrgroup_onlinematkaapp.Loginscreen
import com.live.hrgroup_onlinematkaapp.R


class LogoutFragment : Fragment() {


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment

        val view=inflater.inflate(R.layout.fragment_logout, container, false)
        showLogoutConfirmationDialog()
        val sp = requireActivity().getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE).edit()
        sp.putBoolean("onlineStatus", false)
        sp.apply()

        return view.rootView
    }

    private fun showLogoutConfirmationDialog() {
        val builder = AlertDialog.Builder(requireContext())

        builder.setTitle("Logout")
            .setMessage("Are you sure you want to log out?")
            .setPositiveButton("Yes") { dialogInterface: DialogInterface, i: Int ->
//                clearSharedPreferences()
                dialogInterface.dismiss()
                val intent = Intent(requireActivity(), Loginscreen::class.java)
                startActivity(intent)
                requireActivity().finish()
            }
            .setNegativeButton("No") { dialogInterface: DialogInterface, i: Int ->
                dialogInterface.dismiss()
            }

        val alertDialog: AlertDialog = builder.create()
        alertDialog.show()
    }


}