package com.example.weatherapp;



import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherResponse {
    public String name;
    public Main main;
    public Wind wind;
    public List<Weather> weather;

    public static class Main {
        public double temp;
        public double feels_like;
        public int humidity;
    }

    public static class Wind {
        public double speed;
    }

    public static class Weather {
        public String description;
        public String icon;
    }
}