package com.example.weatherapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CountyAdapter(private val cityList: List<CountryWeather>) :
    RecyclerView.Adapter<CountyAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmoji: TextView = view.findViewById(R.id.rowEmoji)
        val tvCity: TextView = view.findViewById(R.id.rowCity)
        val tvTemp: TextView = view.findViewById(R.id.rowTemp)
        val tvDesc: TextView = view.findViewById(R.id.rowDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_county, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = cityList[position]
        holder.tvCity.text = item.cityName
        holder.tvTemp.text = item.temp
        holder.tvEmoji.text = item.emoji
        holder.tvDesc.text = item.condition
    }

    override fun getItemCount() = cityList.size
}