package com.example.skychat.ui.theme.components

import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skychat.data.WeatherData


@Composable // turns data into an ui element

fun CurrentWeather(weather: WeatherData){
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        ->
        Text(
            text = weather.city,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Today",
            fontSize = 16.sp,
            color = Color.LightGray
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "${weather.temperature}",
            fontSize = 80.sp,
            fontWeight = FontWeight.Light,
            color = Color.White
        )
        Text(
            text = weather.condition,
            fontSize = 20.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "H: ${weather.high}°   L: ${weather.low}°",
            fontSize = 16.sp,
            color = Color.LightGray
        )
    }
}