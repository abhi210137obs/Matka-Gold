package com.live.hrgroup_onlinematkaapp.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.live.hrgroup_onlinematkaapp.ModelClass.GameRate
import com.live.hrgroup_onlinematkaapp.R


class RateAdapter(private val dataList: List<GameRate.Data>) :
    RecyclerView.Adapter<RateAdapter.ExampleViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExampleViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_game_rate, parent, false)
        return ExampleViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExampleViewHolder, position: Int) {
        val data = dataList[position]

        holder.gameTypeTextView.text = data.game_type.toString()
        holder.bidPointsTextView.text = data.bid_points.toString()
        holder.winningPointsTextView.text = data.winning_points.toString()
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    class ExampleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val gameTypeTextView: TextView = itemView.findViewById(R.id.tvName)
        val bidPointsTextView: TextView = itemView.findViewById(R.id.tvRange)
        val winningPointsTextView: TextView = itemView.findViewById(R.id.tvPoints)
    }
}
