package com.live.hrgroup_onlinematkaapp.Adapter

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.CountDownTimer
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.live.hrgroup_onlinematkaapp.ModelClass.GameDataResponse
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.ResultActivity
import com.live.hrgroup_onlinematkaapp.retrofitclass.LogicClass
import com.live.hrgroup_onlinematkaapp.ui.home.GameActivity


import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.*
import java.util.concurrent.TimeUnit

class HomeAdapter(val context: Context,private val dataList: List<GameDataResponse.Game>) : RecyclerView.Adapter<HomeAdapter.ExampleViewHolder>() {
    private val timers: MutableMap<Int, CountDownTimer?> = mutableMapOf()


    class ExampleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
         val gamename: TextView = itemView.findViewById(R.id.Itgamename)
         val gameresult: TextView = itemView.findViewById(R.id.Itresult)
         val closeTime: TextView = itemView.findViewById(R.id.closetime)
         val openTime: TextView = itemView.findViewById(R.id.opentime)
         val img: ImageView = itemView.findViewById(R.id.Itimg)
         val resultImage: ImageView = itemView.findViewById(R.id.ItresultImage)
         val Line: TextView = itemView.findViewById(R.id.Itline)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExampleViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.bet_item, parent, false)
        return ExampleViewHolder(view)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onBindViewHolder(holder: ExampleViewHolder, position: Int) {
        val data = dataList[position]

        holder.openTime.text="Open :"+LogicClass().timeFormatting(data.openTime)
        holder.closeTime.text="Close :"+LogicClass().timeFormatting(data.closeTime)
        holder.gamename.text=data.name


            val ftime: LocalTime = LocalTime.of(23, 59, 59)
            val t = ftime.toString()
            val gtime = LocalTime.now()
            val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            val time = gtime.format(formatter)

            if(data.status == 1) {
                if (time > data.closeTime && time < t) {
                    holder.img.isClickable = false
                    holder.img.setOnClickListener(null)
                    val textColor = ContextCompat.getColor(holder.Line.context, R.color.red)
                   holder.Line.setBackgroundColor(textColor)
                    holder.img.setBackgroundResource(R.drawable.lock)
                } else {
                    val textColor = ContextCompat.getColor(holder.Line.context, R.color.green)
                    holder.Line.setBackgroundColor(textColor)
                    holder.img.setBackgroundResource(R.drawable.unlocked)
                }
            }
            else{
                holder.img.isClickable = false
                holder.img.setOnClickListener(null)

                val textColor = ContextCompat.getColor(holder.Line.context, R.color.red)
                holder.Line.setBackgroundColor(textColor)
                holder.img.setBackgroundResource(R.drawable.lock)
            }

            if (data.result != null) {

                val openPana = data.result.openPana?.toString() ?: "***"
                val openDigit = data.result.openDigit?.toString() ?: "*"
                val closePana = data.result.closePana?.toString() ?: "***"
                val closeDigit = data.result.closeDigit?.toString() ?: "*"

                holder.gameresult.text = "$openPana-$openDigit$closeDigit-$closePana"
            } else {
                holder.gameresult.text = "***-**-***"
            }
            holder.img.setOnClickListener {
                // Check if the market is closed
                if (data.status == 1) {
                    if (time > data.closeTime && time < t) {
                        // Vibrate for 1 second
                        val vibrator =
                                holder.img.context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator?
                        if (vibrator != null) {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                vibrator.vibrate(
                                    VibrationEffect.createOneShot(
                                        1000,
                                        VibrationEffect.DEFAULT_AMPLITUDE
                                    )
                                )
                            } else {
                                // Deprecated in API 26
                                vibrator.vibrate(1000)
                            }
                        }
                    } else {
                        val intent = Intent(holder.img.context, GameActivity::class.java)
                        val sp = holder.img.context.getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE).edit()
                        sp.putInt("gameId", data.gameId)
                        sp.putInt("position", position)
                        sp.apply()

                        intent.putExtra("gameId", data.gameId)
                        intent.putExtra("position",position)
//                        Toast.makeText(context,"${data.gameId}",Toast.LENGTH_SHORT).show()
                        holder.img.context.startActivity(intent)
                    }
                }
                else{
                    val vibrator =
                            holder.img.context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator?
                    if (vibrator != null) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            vibrator.vibrate(
                                VibrationEffect.createOneShot(
                                    1000,
                                    VibrationEffect.DEFAULT_AMPLITUDE
                                )
                            )
                        } else {
                            // Deprecated in API 26
                            vibrator.vibrate(1000)
                        }
                    }
                }
            }

            holder.resultImage.setOnClickListener {
                // Check if the market is closed
                if (false) {
                    // Vibrate for 1 second
                    val vibrator = holder.resultImage.context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator?
                    if (vibrator != null) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            vibrator.vibrate(VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE))
                        } else {
                            // Deprecated in API 26
                            vibrator.vibrate(1000)
                        }
                    }
                } else {
                    val intent = Intent(context, ResultActivity::class.java)
//                    intent.putExtra("gameId", data.gameId)
//                    intent.putExtra("gameName", data.name)
                    val sp = context.getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE).edit()
                    sp.putString("gameName", data.name)
                    sp.putInt("gameId",data.gameId)
                    sp.apply()
                    context.startActivity(intent)
                }
            }
    }

    override fun getItemCount(): Int {
        return dataList.size
    }



    private fun timeFormatting24hour(openTime: String?): CharSequence? {
        if (openTime.isNullOrEmpty()) {
            return null
        }
        val openInputFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        val formattedOpenTime: String
        try {
            val openTimeDate = openInputFormat.parse(openTime)
            val openOutputFormat = SimpleDateFormat("HH:mm", Locale.getDefault()) // Change to 24-hour format
            formattedOpenTime = openTimeDate?.let { openOutputFormat.format(it) }.toString()
            return formattedOpenTime
        } catch (e: ParseException) {
            e.printStackTrace()
            return null
        }
    }


//    fun timer(closeTime: TextView, timer: TextView, closeTime1: String, context: Context, position: Int) {
//        // Existing timer function code...
//        closeTime.text = closeTime1
//
//        // Splitting the close time to hours, minutes, and seconds
//        val parts = closeTime1.split(":")
//        val hour = parts[0].toInt()
//        val minute = parts[1].toInt()
//        val second = parts[2].toInt()
//
//        // Calculating milliseconds from the close time
//        val milliseconds = ((hour * 60 * 60) + (minute * 60) + second) * 1000L
//
//        // Getting the current time
//        val currentTime = LocalTime.now()
//        val chour = currentTime.hour
//        val cminutes = currentTime.minute
//        val csecond = currentTime.second
//
//        // Calculating milliseconds from the current time
//        val cmilliseconds = ((chour * 60 * 60) + (cminutes * 60) + csecond) * 1000L
//
//        // Comparing milliseconds to determine if countdown timer should be started
//        if (milliseconds > cmilliseconds) {
//            // Calculating the remaining milliseconds
//            val finalMillis = milliseconds - cmilliseconds
//
//            // Converting milliseconds to hours, minutes, and seconds
//            val hours = finalMillis / (1000 * 60 * 60)
//            val minutes = (finalMillis % (1000 * 60 * 60)) / (1000 * 60)
//            val seconds = ((finalMillis % (1000 * 60 * 60)) % (1000 * 60)) / 1000
//            val totalMilliseconds = TimeUnit.HOURS.toMillis(hours) +
//                    TimeUnit.MINUTES.toMillis(minutes) +
//                    TimeUnit.SECONDS.toMillis(seconds)
////
//        // Starting the countdown timer if there is no timer running for this item
//        if (timers[position] == null) {
//            timers[position] = object : CountDownTimer(totalMilliseconds, 1000) {
//                override fun onTick(millisUntilFinished: Long) {
//
//                    val hoursUntilFinished = TimeUnit.MILLISECONDS.toHours(millisUntilFinished)
//                    val minutesUntilFinished = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished) % 60
//                    val secondsUntilFinished = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) % 60
//                    timer.text = String.format("%02d:%02d:%02d", hoursUntilFinished, minutesUntilFinished, secondsUntilFinished)
//
//
//                }
//
//                override fun onFinish() {
//
//                    timers[position] = null // Remove timer reference when finished
//                }
//            }.start()
//        }
//    }}

}