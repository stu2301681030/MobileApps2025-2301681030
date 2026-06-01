package com.example.travelapp.Activities;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.Adapters.CategoryAdapter;
import com.example.travelapp.Adapters.PopularAdapter;
import com.example.travelapp.Domains.CategoryDomain;
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView.Adapter adapterCat;
    private PopularAdapter adaptedPopular;
    private RecyclerView recyclerViewPopular, recyclerViewCategory;

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ImageView hamburgerMenu, filterBtn, profileIcon;
    private EditText searchBar;

    private ArrayList<PopularDomain> itemsList = new ArrayList<>();
    private boolean isSpeedDialOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        applySavedTheme();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initNavigationMenu();
        initRecyclerView();
        initSearchAndFilters();
        initBottomNavigation();
        initFlashcards();

        setupOfferButtons();

        profileIcon = findViewById(R.id.imageView3);
        if (profileIcon != null) {
            profileIcon.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ProfileActivity.class)));
        }
    }

    private void setupOfferButtons() {
        View btn1 = findViewById(R.id.viewOfferBtn);
        View btn2 = findViewById(R.id.viewOfferBtn2);
        if (btn1 != null) btn1.setOnClickListener(v -> showLuckyWheelDialog());
        if (btn2 != null) btn2.setOnClickListener(v -> showLuckyWheelDialog());
    }

    public void filterByCategory(String categoryName) {
        ArrayList<PopularDomain> filteredList = new ArrayList<>();
        for (PopularDomain item : itemsList) {
            if (item.getCategory().equalsIgnoreCase(categoryName)) {
                filteredList.add(item);
            }
        }
        if (adaptedPopular != null) {
            adaptedPopular.updateList(filteredList);
        }
    }

    // НОВ МЕТОД: Комбинирано филтриране (Търсачка + Категории от диалог)
    private void applyAllFilters(String query, ArrayList<String> selectedCategories) {
        ArrayList<PopularDomain> filteredList = new ArrayList<>();

        for (PopularDomain item : itemsList) {
            // Проверка за текст (в заглавие или описание)
            boolean matchesQuery = query.isEmpty() ||
                    item.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                    item.getDescription().toLowerCase().contains(query.toLowerCase());

            // Проверка за категории (ако няма избрани тикчета, не филтрираме по тях)
            boolean matchesCategory = selectedCategories.isEmpty();
            for (String cat : selectedCategories) {
                if (item.getDescription().toLowerCase().contains(cat.toLowerCase()) ||
                        item.getCategory().toLowerCase().contains(cat.toLowerCase())) {
                    matchesCategory = true;
                    break;
                }
            }

            if (matchesQuery && matchesCategory) {
                filteredList.add(item);
            }
        }
        if (adaptedPopular != null) {
            adaptedPopular.updateList(filteredList);
        }
    }

    private void showLuckyWheelDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_wheel);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        TextView tvResult = dialog.findViewById(R.id.tvWheelResult);
        Button btnSpin = dialog.findViewById(R.id.btnSpin);

        btnSpin.setOnClickListener(v -> {
            String[] promoCodes = {"PROMO10", "MALDIVES20", "LUCKY50", "GIFT2024"};
            int randomIndex = (int) (Math.random() * promoCodes.length);
            String wonCode = promoCodes[randomIndex];

            tvResult.setText(wonCode);
            btnSpin.setText("ВЗЕМИ ОТСТЪПКАТА");

            btnSpin.setOnClickListener(v1 -> {
                Intent intent = new Intent(MainActivity.this, FinalRegistrationActivity.class);
                intent.putExtra("promo_code", wonCode);
                startActivity(intent);
                dialog.dismiss();
            });
        });

        dialog.show();
    }

    private void applySavedTheme() {
        SharedPreferences sharedPref = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        boolean isNightMode = sharedPref.getBoolean("NightMode", false);
        AppCompatDelegate.setDefaultNightMode(isNightMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }

    private void initNavigationMenu() {
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        hamburgerMenu = findViewById(R.id.hamburgerMenu);

        if (hamburgerMenu != null && drawerLayout != null) {
            hamburgerMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));
        }

        if (navigationView != null) {
            navigationView.setNavigationItemSelectedListener(item -> {
                int id = item.getItemId();

                if (id == R.id.nav_home) {
                    if (recyclerViewPopular != null) recyclerViewPopular.smoothScrollToPosition(0);
                } else if (id == R.id.nav_profile) {
                    startActivity(new Intent(this, ProfileActivity.class));
                } else if (id == R.id.nav_favorites) {
                    startActivity(new Intent(this, FavoritesActivity.class));
                } else if (id == R.id.nav_settings) {
                    startActivity(new Intent(this, SettingsActivity.class));
                } else if (id == R.id.nav_flights) {
                    startActivity(new Intent(this, FlightsActivity.class));
                } else if (id == R.id.nav_housing) {
                    startActivity(new Intent(this, HousingActivity.class));
                } else if (id == R.id.nav_cars) {
                    startActivity(new Intent(this, RentCarActivity.class));
                } else if (id == R.id.nav_cruises) {
                    startActivity(new Intent(this, CruiseMapActivity.class));
                } else if (id == R.id.giftBtn) {
                    startActivity(new Intent(this, GiftCardsActivity.class));
                } else if (id == R.id.nav_logout) {
                    Intent intent = new Intent(MainActivity.this, IntroActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }

                if (drawerLayout != null) drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            });
        }
    }

    private void initBottomNavigation() {
        ImageView homeBtn = findViewById(R.id.homeBtn);
        ImageView profileBtn = findViewById(R.id.profileBtn);
        ImageView heartBtn = findViewById(R.id.heartBtn);
        ImageView settingsBtn = findViewById(R.id.settingsBtn);

        FloatingActionButton mainActionButton = findViewById(R.id.fab);
        LinearLayout speedDialMenu = findViewById(R.id.speedDialMenu);

        if (mainActionButton != null && speedDialMenu != null) {
            mainActionButton.setOnClickListener(v -> {
                if (!isSpeedDialOpen) showSpeedDial(speedDialMenu, mainActionButton);
                else closeSpeedDial(speedDialMenu, mainActionButton);
            });
        }

        if (homeBtn != null) homeBtn.setOnClickListener(v -> {
            if (recyclerViewPopular != null) recyclerViewPopular.smoothScrollToPosition(0);
        });
        if (profileBtn != null) profileBtn.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        if (heartBtn != null) heartBtn.setOnClickListener(v -> startActivity(new Intent(this, FavoritesActivity.class)));
        if (settingsBtn != null) settingsBtn.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
    }

    private void showSpeedDial(LinearLayout menu, View btn) {
        isSpeedDialOpen = true;
        menu.setVisibility(View.VISIBLE);
        menu.setAlpha(0f);
        menu.setTranslationY(100f);
        menu.animate().alpha(1f).translationY(0f).setDuration(300).start();
        if (btn != null) btn.animate().rotation(45f).setDuration(300).start();
    }

    private void closeSpeedDial(LinearLayout menu, View btn) {
        isSpeedDialOpen = false;
        menu.animate().alpha(0f).translationY(100f).setDuration(300).withEndAction(() -> menu.setVisibility(View.GONE)).start();
        if (btn != null) btn.animate().rotation(0f).setDuration(300).start();
    }

    private void initRecyclerView() {
        itemsList = new ArrayList<>();
        itemsList.add(new PopularDomain("Miami Beach", "Маями Бийч", "Добре дошли в Маями, най-бляскавата дестинация на Флорида. От плажове от световна класа до архитектура на арт деко, пулсиращ нощен живот и автентична латинска култура, тук ще намерите богатство от вълнуващо разнообразие.", 3, true, 4.8, "miami_beach", "miami_beach", true, 1200,"Плажове"));
        itemsList.add(new PopularDomain("Къмпинг Къпиносвки манастир", "България", "Планирайте своята почивка в Къмпинг Къпиновски и се потопете в красотата на балканската природа! Очакват Ви приключения, зелени гори и спокойствие край живописния район на Капиновския манастир. Новото попълнение в Къмпинг Къпиновски са нашите премиум платки, подходящи за до 4 души. Те са напълно оборудвани с всичко необходимо за комфортен престой", 80, false, 4.5, "camping", "camping", false, 2500, "Къмпинги"));
        itemsList.add(new PopularDomain("Вековна букова гора", "България", "Вековната букова гора е защитена местност в землището на село Граница, община Кюстендил, област Кюстендил, на площ от 1,30 хектара. Обявена е за защитена местност със Заповед No 420 от 14 ноември 1995 г. Защитената местност е в територията на Държавно ловно стопанство „Осогово“ - гр.Кюстендил.", 50, true, 4.9, "vekovnost", "vekovnost", true, 500,"Гори"));
        itemsList.add(new PopularDomain("Пустинята Гоби", "Северен Китай", "Пустинята Гоби е мистично място. Това е общо название на пустинни и полупустинни райони в северната и североизточната част на Централна Азия. Те представляват равнинни или хълмисти местности с оскъдна растителност, често с каменисти или засолени почви, лишени от повърхностни води.", 0, true, 6.9, "gobi", "gobi", true, 2000,"Пустини"));
        itemsList.add(new PopularDomain("Боровец", "България", "Боровец е първият планински курорт в България. Намира се в община Самоков, Софийска област. Според Националния статистически институт, към 2020 година комплексът разполага с 4536 легла в 28 места за настаняване, броят на нощувките е 338 хиляди, а на пренощувалите – 98 хиляди души.", 0, true, 5.9, "borovets", "borovets", true, 1500,"Планини"));

        recyclerViewPopular = findViewById(R.id.view_pop);
        if (recyclerViewPopular != null) {
            recyclerViewPopular.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            adaptedPopular = new PopularAdapter(itemsList);
            recyclerViewPopular.setAdapter(adaptedPopular);
        }

        ArrayList<CategoryDomain> catsList = new ArrayList<>();
        catsList.add(new CategoryDomain("Плажове", "beaches"));
        catsList.add(new CategoryDomain("Къмпинги", "kumping"));
        catsList.add(new CategoryDomain("Планини", "mountains"));
        catsList.add(new CategoryDomain("Пустини", "deserts"));
        catsList.add(new CategoryDomain("Гори", "forest"));

        recyclerViewCategory = findViewById(R.id.view_cat);
        if (recyclerViewCategory != null) {
            recyclerViewCategory.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            adapterCat = new CategoryAdapter(catsList);
            recyclerViewCategory.setAdapter(adapterCat);
        }
    }

    private void initSearchAndFilters() {
        searchBar = findViewById(R.id.editTextText);
        filterBtn = findViewById(R.id.imageView5);
        if (searchBar != null) {
            searchBar.setOnEditorActionListener((v, actionId, event) -> {
                if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE ||
                        (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                    // Търсене по текст (предаваме празен списък за категории)
                    applyAllFilters(searchBar.getText().toString(), new ArrayList<>());
                    return true;
                }
                return false;
            });
        }
        if (filterBtn != null) filterBtn.setOnClickListener(v -> showFilterDialog());
    }

    private void showFilterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_filters, null);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        // Намиране на CheckBoxes от диалога
        CheckBox checkHotel = dialogView.findViewById(R.id.checkHotel);
        CheckBox checkCamping = dialogView.findViewById(R.id.checkCamping);
        CheckBox checkMountain = dialogView.findViewById(R.id.checkMountain);
        CheckBox checkBeach = dialogView.findViewById(R.id.checkBeach);
        Button btnApply = dialogView.findViewById(R.id.btnApplyFilters);

        if (btnApply != null) {
            btnApply.setOnClickListener(v -> {
                ArrayList<String> selected = new ArrayList<>();
                if (checkHotel != null && checkHotel.isChecked()) selected.add("хотел");
                if (checkCamping != null && checkCamping.isChecked()) selected.add("къмпинг");
                if (checkMountain != null && checkMountain.isChecked()) selected.add("планин");
                if (checkBeach != null && checkBeach.isChecked()) selected.add("плаж");

                applyAllFilters(searchBar.getText().toString(), selected);
                dialog.dismiss();
            });
        }
        dialog.show();
    }

    private void initFlashcards() {
        View flashcard1 = findViewById(R.id.flashcard1);
        if (flashcard1 != null) {
            flashcard1.setOnClickListener(v -> toggleCard(findViewById(R.id.card1_front), findViewById(R.id.card1_back)));
        }

        View flashcard2 = findViewById(R.id.flashcard2);
        if (flashcard2 != null) {
            flashcard2.setOnClickListener(v -> toggleCard(findViewById(R.id.card2_front), findViewById(R.id.card2_back)));
        }
    }

    private void toggleCard(View front, View back) {
        if (front == null || back == null) return;
        if (front.getVisibility() == View.VISIBLE) {
            front.setVisibility(View.INVISIBLE);
            back.setVisibility(View.VISIBLE);
        } else {
            front.setVisibility(View.VISIBLE);
            back.setVisibility(View.INVISIBLE);
        }
    }
}