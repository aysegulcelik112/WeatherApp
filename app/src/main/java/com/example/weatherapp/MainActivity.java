package com.example.weatherapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText etCity;
    Button btnSearch, btnFavorites, btnDetail, btnSaveFavorite;
    TextView tvCity, tvTemp, tvDesc;

    WeatherResponse currentWeather;
    String currentCity;

    final String API_KEY = "d0768771d5ed4255ea8c6f69c3dc5f7e";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCity = findViewById(R.id.etCity);
        btnSearch = findViewById(R.id.btnSearch);
        btnFavorites = findViewById(R.id.btnFavorites);
        btnDetail = findViewById(R.id.btnDetail);
        btnSaveFavorite = findViewById(R.id.btnSaveFavorite);
        tvCity = findViewById(R.id.tvCity);
        tvTemp = findViewById(R.id.tvTemp);
        tvDesc = findViewById(R.id.tvDesc);

        btnSearch.setOnClickListener(v -> {
            String city = etCity.getText().toString().trim();
            if (!city.isEmpty()) fetchWeather(city);
            else Toast.makeText(this, "Şehir girin!", Toast.LENGTH_SHORT).show();
        });

        btnFavorites.setOnClickListener(v -> {
            startActivity(new Intent(this, FavoritesActivity.class));
        });

        btnDetail.setOnClickListener(v -> {
            if (currentWeather != null) {
                Intent intent = new Intent(this, DetailActivity.class);
                intent.putExtra("city", currentCity);
                intent.putExtra("temp", currentWeather.main.temp);
                intent.putExtra("feels", currentWeather.main.feels_like);
                intent.putExtra("humidity", currentWeather.main.humidity);
                intent.putExtra("wind", currentWeather.wind.speed);
                startActivity(intent);
            }
        });

        btnSaveFavorite.setOnClickListener(v -> {
            if (currentCity != null) {
                AppDatabase db = AppDatabase.getInstance(this);
                db.favoriteCityDao().insert(new FavoriteCity(currentCity));
                Toast.makeText(this, currentCity + " favorilere eklendi!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchWeather(String city) {
        RetrofitClient.getInstance().getApi()
                .getWeather(city, API_KEY, "metric", "tr")
                .enqueue(new Callback<WeatherResponse>() {
                    @Override
                    public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            currentWeather = response.body();
                            currentCity = currentWeather.name;

                            tvCity.setText(currentWeather.name);
                            tvTemp.setText((int) currentWeather.main.temp + "°C");
                            tvDesc.setText(currentWeather.weather.get(0).description);

                            btnDetail.setVisibility(View.VISIBLE);
                            btnSaveFavorite.setVisibility(View.VISIBLE);

                            Intent serviceIntent = new Intent(MainActivity.this, WeatherUpdateService.class);
                            serviceIntent.putExtra("city", currentWeather.name);
                            startService(serviceIntent);
                        } else {
                            Toast.makeText(MainActivity.this, "Şehir bulunamadı!", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<WeatherResponse> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Bağlantı hatası!", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}