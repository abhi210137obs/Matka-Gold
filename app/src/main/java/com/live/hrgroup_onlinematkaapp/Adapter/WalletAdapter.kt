package com.live.hrgroup_onlinematkaapp.Adapter
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.live.hrgroup_onlinematkaapp.ModelClass.WalletModelHis
import com.live.hrgroup_onlinematkaapp.R
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class WalletAdapter(private val dataList: List<WalletModelHis.Data>) :
    RecyclerView.Adapter<WalletAdapter.WalletViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WalletViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.itme_wallet, parent, false)
        return WalletViewHolder(view)
    }

    override fun onBindViewHolder(holder: WalletViewHolder, position: Int) {
        val data = dataList[position]
        holder.bind(data)
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    class WalletViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val id : TextView = itemView.findViewById(R.id.tx1)
        private val type : TextView = itemView.findViewById(R.id.tx2)
        private val point: TextView = itemView.findViewById(R.id.tx3)
        private val  date: TextView = itemView.findViewById(R.id.tx4)



            fun bind(currentItem: WalletModelHis.Data) {
                id.text = currentItem.note
                point.text = "$" + currentItem.points.toString()
                type.text = if (currentItem.type == 1) "credit" else "debit"

                // Parse the date string into desired format
                val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                val outputFormat = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()) // Change the output format to include AM/PM
                try {
                    val parsedDate = inputFormat.parse(currentItem.created_at)
                    parsedDate?.let {
                        val formattedDate = outputFormat.format(parsedDate)
                        date.text = formattedDate
                    }
                } catch (e: ParseException) {
                    e.printStackTrace()
                    // Handle parsing exception if needed
                    date.text = currentItem.created_at // Set default date string if parsing fails
                }
            }
        }


    }
