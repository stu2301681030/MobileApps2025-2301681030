package com.example.travelapp.Database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.travelapp.Domains.PopularDomain;
import java.util.List;

@Dao
public interface FavoriteDao {
    @Insert
    void insertFavorite(PopularDomain item);

    @Query("SELECT * FROM favorites_table")
    List<PopularDomain> getAllFavorites();

    @Query("DELETE FROM favorites_table WHERE title = :title")
    void deleteByTitle(String title);

    @Query("SELECT EXISTS(SELECT * FROM favorites_table WHERE title = :title)")
    boolean isFavorite(String title);
}