package com.live.hrgroup_onlinematkaapp.Adapter

import android.content.Context

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

import com.bumptech.glide.Glide
import com.live.hrgroup_onlinematkaapp.ModelClass.BannerModel
import com.live.hrgroup_onlinematkaapp.R


class ViewPagerAdapter(val context: Context, private val dataList:List<BannerModel.Data>):RecyclerView.Adapter<ViewPagerAdapter.ViewHolder>() {


    inner class ViewHolder(view: View):RecyclerView.ViewHolder(view){
        var imageView:ImageView=view.findViewById(R.id.myimage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.slider_layout,parent,false))
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        Glide.with(holder.itemView)
            .load(dataList[position].sliderImage)
            .fitCenter()
            .into(holder.imageView)
    }


}