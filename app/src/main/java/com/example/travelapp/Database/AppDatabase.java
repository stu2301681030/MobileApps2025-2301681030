package com.example.travelapp.Database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.travelapp.Domains.PopularDomain;

@Database(entities = {PopularDomain.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;
    public abstract FavoriteDao favoriteDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "travel_db")
                    .allowMainThreadQueries() // Позволява работа в главната нишка за лесно тестване
                    .fallbackToDestructiveMigration() // Изтрива старата база при промяна на версията
                    .build();
        }
        return instance;
    }
}