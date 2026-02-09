package com.live.hrgroup_onlinematkaapp.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.live.hrgroup_onlinematkaapp.ModelClass.WinHistoryModel
import com.live.hrgroup_onlinematkaapp.R

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale


class WinHistoryAdapter(val context: Context, private val dataList: List<WinHistoryModel.Data>?) :
    RecyclerView.Adapter<WinHistoryAdapter.WinHistoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WinHistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_win_history, parent, false)
        return WinHistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: WinHistoryViewHolder, position: Int) {
        val data = dataList?.get(position)
        data?.let { holder.bind(it) }
    }

    override fun getItemCount(): Int {
        return dataList?.size ?: 0
    }


    class WinHistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val id: TextView = itemView.findViewById(R.id.gameName1)
        private val type: TextView = itemView.findViewById(R.id.gametype1)
        private val session: TextView = itemView.findViewById(R.id.Session1)
        private val point: TextView = itemView.findViewById(R.id.points1)
        private val bidnumbar: TextView = itemView.findViewById(R.id.bidNumber1)
        private val date: TextView = itemView.findViewById(R.id.date1)

        fun bind(currentItem: WinHistoryModel.Data) {
            id.text = if (currentItem.gameName != null) currentItem.gameName.toString() else "defaultText"
            point.text = "Point Amount:-  ${currentItem.points}"
            bidnumbar.text = "Win Amount:- ${currentItem.winningByX}"
            type.text = currentItem.gameType
            session.text = if (currentItem.session == 1) "open" else "close"

            // Format the date string
            val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault())

            try {
                val parsedDate = inputFormat.parse(currentItem.created_at)
                val formattedDate = outputFormat.format(parsedDate)
                date.text = formattedDate
            } catch (e: ParseException) {
                e.printStackTrace()
            }
        }
    }
}




