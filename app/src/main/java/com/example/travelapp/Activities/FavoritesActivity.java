package com.example.travelapp.Activities;

import com.example.travelapp.Database.AppDatabase;
import com.example.travelapp.Database.FavoriteDao;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.Adapters.FavoriteAdapter;
import com.example.travelapp.Database.AppDatabase;
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;

import java.util.ArrayList;
import java.util.List;

public class FavoritesActivity extends AppCompatActivity {
    private RecyclerView recyclerViewFavorites;
    private FavoriteAdapter adapterFavorites;
    private ArrayList<PopularDomain> favoriteItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        initFavorites();
        initBottomNavigation();

        ImageView backBtn = findViewById(R.id.backBtn);
        if (backBtn != null) {
            backBtn.setOnClickListener(v -> finish());
        }
    }

    private void initFavorites() {
        // Връзка с Room
        AppDatabase db = AppDatabase.getInstance(this);

        // READ: Взимаме абсолютно всичко, което е записано в таблицата
        List<PopularDomain> itemsFromDb = db.favoriteDao().getAllFavorites();
        favoriteItems = new ArrayList<>(itemsFromDb);

        // Ако базата е празна (първо стартиране), можеш да добавиш
        // базовите си дестинации автоматично, за да не е празен екрана
        if (favoriteItems.isEmpty()) {
            db.favoriteDao().insertFavorite(new PopularDomain("Miami Beach", "Маями Бийч", "Добре дошли в Маями...", 3, true, 4.8, "miami_beach", "miami_beach", true, 1200, "Плажове"));
            db.favoriteDao().insertFavorite(new PopularDomain("Боровец", "България", "Боровец е първият планински курорт...", 0, true, 5.9, "borovets", "borovets", true, 1500, "Планини"));

            // Обновяваме списъка след добавянето
            favoriteItems = new ArrayList<>(db.favoriteDao().getAllFavorites());
        }

        // Инициализиране на RecyclerView
        recyclerViewFavorites = findViewById(R.id.view_fav);
        if (recyclerViewFavorites != null) {
            recyclerViewFavorites.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            adapterFavorites = new FavoriteAdapter(favoriteItems);
            recyclerViewFavorites.setAdapter(adapterFavorites);
        }
    }

    private void initBottomNavigation() {
        ImageView homeBtn = findViewById(R.id.homeBtn);
        ImageView profileBtn = findViewById(R.id.profileBtn);
        ImageView settingsBtn = findViewById(R.id.settingsBtn);

        if (homeBtn != null) homeBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
        if (profileBtn != null) profileBtn.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        if (settingsBtn != null) settingsBtn.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
    }
}