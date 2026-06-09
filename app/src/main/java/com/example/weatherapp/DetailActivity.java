package com.example.weatherapp;



import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String city = getIntent().getStringExtra("city");
        double temp = getIntent().getDoubleExtra("temp", 0);
        double feels = getIntent().getDoubleExtra("feels", 0);
        int humidity = getIntent().getIntExtra("humidity", 0);
        double wind = getIntent().getDoubleExtra("wind", 0);

        ((TextView) findViewById(R.id.tvDetailCity)).setText("📍 " + city);
        ((TextView) findViewById(R.id.tvDetailTemp)).setText("🌡 Sıcaklık: " + (int) temp + "°C");
        ((TextView) findViewById(R.id.tvDetailFeels)).setText("🤔 Hissedilen: " + (int) feels + "°C");
        ((TextView) findViewById(R.id.tvDetailHumidity)).setText("💧 Nem: %" + humidity);
        ((TextView) findViewById(R.id.tvDetailWind)).setText("💨 Rüzgar: " + wind + " m/s");
    }
}