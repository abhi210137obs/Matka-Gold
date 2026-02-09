package com.live.hrgroup_onlinematkaapp.Adapter


import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.live.hrgroup_onlinematkaapp.ModelClass.BidHistoryModel
import com.live.hrgroup_onlinematkaapp.R
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*



class BidHistoryAdapter( private val dataList: List<BidHistoryModel.Data>) :
    RecyclerView.Adapter<BidHistoryAdapter.BidHistoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BidHistoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_bid_history, parent, false)
        return BidHistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: BidHistoryViewHolder, position: Int) {
        val data = dataList[position]
        holder.bind(data)
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    class BidHistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val id: TextView = itemView.findViewById(R.id.gameName)
        private val type: TextView = itemView.findViewById(R.id.gametype)
        private val session: TextView = itemView.findViewById(R.id.Session)
        private val point: TextView = itemView.findViewById(R.id.points)
        private val bidnumbar:TextView= itemView.findViewById(R.id.bidNumber)
        private val date: TextView = itemView.findViewById(R.id.date)

        fun bind( currentItem: BidHistoryModel.Data) {
            id.text = currentItem.gameName
            point.text = "Point Amount:-  ${currentItem.points}"

            val openPana = currentItem.open_pana?.takeIf { it != 0 }?.toString() ?: ""
            val openDigit = currentItem.open_digit?.takeIf { it != 0 }?.toString() ?: ""
            val closePana = currentItem.close_pana?.takeIf { it != 0 }?.toString() ?: ""
            val closeDigit = currentItem.close_digit?.takeIf { it != 0 }?.toString() ?: ""

            val text = "Bid Number:- $openPana $openDigit $closePana $closeDigit"
            bidnumbar.text = text

            type.text = currentItem.gameType
            session.text = if (currentItem.session == 1) "open" else "close"

            // Parse the date string into desired format
            val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault())
            try {
                val date = inputFormat.parse(currentItem.created_at)
                date?.let {
                    val formattedDate = outputFormat.format(date)
                    this.date.text = formattedDate
                }
            } catch (e: ParseException) {
                e.printStackTrace()
                // Handle parsing exception if needed
                this.date.text = currentItem.created_at // Set default date string if parsing fails
            }
        }



    }
}
