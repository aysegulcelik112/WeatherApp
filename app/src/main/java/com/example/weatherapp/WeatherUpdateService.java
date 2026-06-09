package com.example.weatherapp;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherUpdateService extends Service {

    private Handler handler;
    private String cityName;
    private double lastTemp = Double.MIN_VALUE;
    final String API_KEY = "YOUR_API_KEY"; // ← kendi key'in

    private Runnable updateTask = new Runnable() {
        @Override
        public void run() {
            if (cityName != null) checkWeather();
            handler.postDelayed(this, 30000);
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        handler = new Handler(Looper.getMainLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            cityName = intent.getStringExtra("city");
        }
        handler.post(updateTask);
        return START_STICKY;
    }

    private void checkWeather() {
        RetrofitClient.getInstance().getApi()
                .getWeather(cityName, API_KEY, "metric", "tr")
                .enqueue(new Callback<WeatherResponse>() {
                    @Override
                    public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            double newTemp = response.body().main.temp;
                            Log.d("WeatherService", cityName + " sıcaklık: " + newTemp);
                            lastTemp = newTemp;
                        }
                    }
                    @Override
                    public void onFailure(Call<WeatherResponse> call, Throwable t) {
                        Log.e("WeatherService", "Hata: " + t.getMessage());
                    }
                });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateTask);
    }

    @Override
    public IBinder onBind(Intent intent) { return null; }
}