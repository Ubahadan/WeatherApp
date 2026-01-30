package com.example.weatherapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: CountyAdapter
    private val cityDataList = mutableListOf<CountryWeather>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val africanCapitals = listOf(
            "Nairobi", "Addis Ababa", "Cairo", "Lagos", "Johannesburg", "Kinshasa", "Dar es Salaam",
            "Accra", "Algiers", "Luanda", "Khartoum", "Rabat", "Dakar", "Harare", "Lusaka",
            "Kigali", "Kampala", "Bamako", "Antananarivo", "Maputo", "Lilongwe", "Windhoek",
            "Gaborone", "Mogadishu", "Djibouti", "Asmara", "Abidjan", "Libreville", "Brazzaville",
            "Bujumbura", "Yaounde", "Banjul", "Conakry", "Bissau", "Monrovia", "Freetown", "Niamey",
            "N'Djamena", "Bangui", "Nouakchott", "Praia", "Victoria", "Port Louis", "Sao Tome"
        )


        africanCapitals.forEach { name ->
            cityDataList.add(CountryWeather(name))
        }

        val rv = findViewById<RecyclerView>(R.id.rvCounties)
        rv.layoutManager = LinearLayoutManager(this)
        adapter = CountyAdapter(cityDataList)
        rv.adapter = adapter


        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(WeatherApi::class.java)


        for (i in africanCapitals.indices) {
            api.getCurrentWeather(africanCapitals[i], "afe8f32d02d27311bed921e40b7c8d83")
                .enqueue(object : Callback<WeatherReaction> {
                    override fun onResponse(call: Call<WeatherReaction>, response: Response<WeatherReaction>) {
                        if (response.isSuccessful) {
                            val body = response.body()
                            cityDataList[i].temp = "${body?.main?.temp?.toInt()}°C"
                            val desc = body?.weather?.get(0)?.description ?: ""
                            cityDataList[i].condition = desc.replaceFirstChar { it.uppercase() }
                            cityDataList[i].emoji = getWeatherEmoji(desc)
                            adapter.notifyItemChanged(i)
                        }
                    }

                    override fun onFailure(call: Call<WeatherReaction>, t: Throwable) {
                        cityDataList[i].condition = "Error"
                        adapter.notifyItemChanged(i)
                    }
                })
        }
    }

    fun getWeatherEmoji(desc: String): String {
        val d = desc.lowercase()
        return when {
            d.contains("rain") || d.contains("drizzle") -> "🌧️"
            d.contains("thunderstorm") -> "⛈️"
            d.contains("cloud") -> "☁️"
            d.contains("clear") || d.contains("sun") -> "☀️"
            d.contains("mist") || d.contains("haze") || d.contains("fog") -> "🌫️"
            else -> "🌍"
        }
    }
}