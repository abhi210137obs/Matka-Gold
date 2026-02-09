package com.live.hrgroup_onlinematkaapp.Adapter
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.live.hrgroup_onlinematkaapp.ModelClass.ResultModel
import com.live.hrgroup_onlinematkaapp.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ResultAdapter(val context: Context, private val dataList : List<ResultModel.Data>): RecyclerView.Adapter<ResultAdapter.ViewHolder>() {
    class ViewHolder(view: View):RecyclerView.ViewHolder(view){
        var resultday: TextView =itemView.findViewById(R.id.resultday)
        var resultdate: TextView=itemView.findViewById(R.id.resultdate)
        var openPana: TextView=itemView.findViewById(R.id.openPana)
        var openDigitCloseDigit: TextView=itemView.findViewById(R.id.openDigitcloseDigit)
        var closePana: TextView=itemView.findViewById(R.id.closePanna)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.result_item_layout,parent,false))
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data=dataList[position]
        val dateFormatPattern = "yyyy-MM-dd"
        holder.resultdate.text=data.resultDate
        holder.resultday.text=getWeekdayFromString(data.resultDate, dateFormatPattern)
        holder.openPana.text=data.openPana.toString()
        holder.openDigitCloseDigit.text=data.openDigit.toString() + data.closeDigit.toString()
        holder.closePana.text=data.closePana.toString()

}
    private fun getWeekdayFromString(dateString: String, dateFormatPattern: String): String {
        val dateFormat = SimpleDateFormat(dateFormatPattern, Locale.getDefault())
        val date = dateFormat.parse(dateString)
        return getWeekdayFromDate(date)
    }
    private fun getWeekdayFromDate(date: Date?): String {
        val dayOfWeekFormat = SimpleDateFormat("EEEE", Locale.getDefault())
        return dayOfWeekFormat.format(date!!)
    }
}