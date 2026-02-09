package com.live.hrgroup_onlinematkaapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import com.google.android.material.navigation.NavigationView
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import com.live.hrgroup_onlinematkaapp.databinding.ActivityHomeScreenBinding
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.viewmodal.HomeViewModal

import kotlinx.coroutines.launch

class HomeScreen : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityHomeScreenBinding
    private val viewModal:HomeViewModal by viewModels()
    private val retrofitClass = RetrofitClass()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(this,R.layout.activity_home_screen)
        binding.homescreen=viewModal
        setSupportActionBar(binding.toolbar)
        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_content_home_screen)
        lifecycleScope.launch {
            try {
                if (retrofitClass.hideView() == 1) {
                    navView.menu.findItem(R.id.nav_addFund).isVisible = false
                    navView.menu.findItem(R.id.nav_withDrawFund).isVisible = false
                    navView.menu.findItem(R.id.nav_statement).isVisible = false
                } else {
                    navView.menu.findItem(R.id.nav_addFund).isVisible = true
                    navView.menu.findItem(R.id.nav_withDrawFund).isVisible = true
                    navView.menu.findItem(R.id.nav_statement).isVisible = true
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        val headerView = navView.getHeaderView(0)
        navView.menu.findItem(R.id.share_with_friends).setOnMenuItemClickListener {

            try {
                lifecycleScope.launch {
                    try {
                        val appUrl = retrofitClass.getAppUrl(this@HomeScreen)
                        val shareIntent = Intent(Intent.ACTION_SEND)
                        shareIntent.setType("text/plain")
                        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "My application name")
                        var shareMessage = "\nLet me recommend you this application\n\n"
//                shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID + "\n\n"
                        shareMessage = shareMessage + appUrl + "\n\n"
                        shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage)
                        startActivity(Intent.createChooser(shareIntent, "choose one"))
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            } catch (e: java.lang.Exception) {
                //e.toString();
            }
            true
        }
        val textViewEmail = headerView.findViewById<TextView>(R.id.prEmail)
        val textViewName = headerView.findViewById<TextView>(R.id.prName)
        retrofitClass.getNameAndEmail(LogicClass().userId(this), this, textViewName, textViewEmail)

        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home,
                R.id.ic_profile,
                R.id.nav_addFund,
                R.id.nav_withDrawFund,
                R.id.nav_statement,
                R.id.nav_bidHistory,
                R.id.nav_WinHistory,
                R.id.nav_gameRate,
                R.id.share_with_friends,
                R.id.nav_logout
            ), drawerLayout
        )

//        appBarConfiguration= AppBarConfiguration(setOf(R.id.nav_home),drawerLayout)

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_home_screen)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }


}