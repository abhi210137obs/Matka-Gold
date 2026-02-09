package com.live.hrgroup_onlinematkaapp
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {


override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


            val sh = getSharedPreferences("MySharedPref", MODE_PRIVATE)
             val check = sh.getBoolean("onlineStatus", false)


        Handler().postDelayed({



                  if (check) {
                      val intent = Intent(this@MainActivity, HomeScreen::class.java)
                      startActivity(intent)
                      finish()
                  } else {
                      val intent = Intent(this@MainActivity, Loginscreen::class.java)
                      startActivity(intent)
                      finish()

                  }
                              },2000)

}

}
