package com.example.weatherapp;



import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.ArrayList;

public class FavoritesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        ListView lv = findViewById(R.id.lvFavorites);
        AppDatabase db = AppDatabase.getInstance(this);
        List<FavoriteCity> cities = db.favoriteCityDao().getAll();

        List<String> cityNames = new ArrayList<>();
        for (FavoriteCity c : cities) cityNames.add(c.cityName);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, cityNames);
        lv.setAdapter(adapter);

        if (cities.isEmpty()) {
            Toast.makeText(this, "Henüz favori şehir yok!", Toast.LENGTH_SHORT).show();
        }
    }
}