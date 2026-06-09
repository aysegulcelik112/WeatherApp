package com.example.weatherapp;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {FavoriteCity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract FavoriteCityDao favoriteCityDao();

    private static AppDatabase instance;

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "weather_db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}