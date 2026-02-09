package com.live.hrgroup_onlinematkaapp.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.live.hrgroup_onlinematkaapp.Bid.*
import com.live.hrgroup_onlinematkaapp.databinding.ActivityGameBinding


class GameActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sh = getSharedPreferences("MySharedPref", MODE_PRIVATE)
        val gameId = sh.getInt("gameId", 0)
        val position = sh.getInt("position", 0)
        val sp = getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE).edit()

//        val gameId = intent.extras?.getInt("gameId")
//        val position = intent.extras?.getInt("position")

        binding.singlejodi.setOnClickListener {
            sp.putInt("gameType", 1)
            sp.apply()
            startNewActivity<SingleDigit>(1, gameId.toString().toInt(), position, "SingleDigit")
        }
        binding.jodiDigit.setOnClickListener {
            sp.putInt("gameType", 2)
            sp.apply()
            startNewActivity<JodiDigit>(2, gameId.toString().toInt(), position, "JodiDigit")
        }
        binding.singlePanna.setOnClickListener {
            sp.putInt("gameType", 3)
            sp.apply()
            startNewActivity<SinglePanna>(3, gameId.toString().toInt(), position, "SinglePanna")
        }
        binding.doublePanna.setOnClickListener {
            sp.putInt("gameType", 4)
            sp.apply()
            startNewActivity<DoublePanna>(4, gameId.toString().toInt(), position, "DoublePanna")
        }
        binding.triplePanna.setOnClickListener {
            sp.putInt("gameType", 5)
            sp.apply()
            startNewActivity<TriplePanna>(5, gameId.toString().toInt(), position, "TriplePanna")
        }
        binding.halfsangam.setOnClickListener {
            sp.putInt("gameType", 6)
            sp.apply()
            startNewActivity<HalfSangam>(6, gameId.toString().toInt(), position, "HalfSangam")
        }
        binding.fullSangam.setOnClickListener {
            sp.putInt("gameType", 7)
            sp.apply()
            startNewActivity<FullSangam>(7, gameId.toString().toInt(), position, "FullSangam")
        }
    }

    private inline fun <reified T : AppCompatActivity> startNewActivity(
        gameType: Int,
        gameId: Int,
        position: Int?,
        gameName: String
    ) {
        val intent = Intent(this, T::class.java)
        intent.putExtra("gameType", gameType)
        intent.putExtra("gameID", gameId)
        intent.putExtra("gameText", gameName)
        intent.putExtra("position", position)
        startActivity(intent)
        finish()
    }
}
