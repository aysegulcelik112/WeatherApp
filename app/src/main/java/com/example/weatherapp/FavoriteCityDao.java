package com.example.weatherapp;



import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface FavoriteCityDao {
    @Insert
    void insert(FavoriteCity city);

    @Delete
    void delete(FavoriteCity city);

    @Query("SELECT * FROM favorite_cities")
    List<FavoriteCity> getAll();
}
