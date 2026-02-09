package com.live.hrgroup_onlinematkaapp.retrofitclass

import android.content.Context
import android.content.SharedPreferences
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale


class LogicClass {
    fun userId(context: Context): Int {
        val sh: SharedPreferences = context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
        return sh.getInt("id", 0)
    }

    fun gameId(context: Context): Int {
        val sh: SharedPreferences = context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
        return sh.getInt("gameId", 0)
    }
    fun amount(context: Context): Int {
        val sh: SharedPreferences = context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
        return sh.getInt("tamount", 0)
    }
    fun gamePosition(context: Context): Int {
        val sh: SharedPreferences = context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
        return sh.getInt("position", 0)
    }
    fun gameType(context: Context): Int {
        val sh: SharedPreferences = context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
        return sh.getInt("gameType", 0)
    }

    fun gameName(context: Context): String {
        val sh: SharedPreferences = context.getSharedPreferences("MySharedPref", Context.MODE_PRIVATE)
        return sh.getString("gameName", "")!!
    }

    fun date(): String? {
        val gdate = LocalDate.now()
        val dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        return gdate.format(dateFormat)

    }
    fun time(): String? {
        val gtime = LocalTime.now()
        val formatter = DateTimeFormatter.ofPattern("hh:mm a")
        return gtime.format(formatter)
    }

    fun timeFormatting(openTime: String?): CharSequence? {
        if (openTime.isNullOrEmpty()) {
            return null
        }
        val openInputFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        val formattedOpenTime: String
        try {
            val openTimeDate = openInputFormat.parse(openTime)
            val openOutputFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
            formattedOpenTime = openTimeDate?.let { openOutputFormat.format(it) }.toString()
            formattedOpenTime
        } catch (e: ParseException) {
            e.printStackTrace()
            return null
        }
        return "$formattedOpenTime"
    }


//    android:onCheckedChanged="@{(group, checkedId) -> doublePana.onRadioChanged(group, checkedId)}"

}