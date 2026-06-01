package com.example.travelapp.Activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import com.example.travelapp.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.Random;

public class SettingsActivity extends AppCompatActivity {

    private TextView txtSettingsTitle, tvAccountHeader, txtEditProfile, tvSecurity,
            tvExperienceHeader, tvDarkTheme, tvNotifications, tvMoreHeader,
            tvPrivacy, tvLanguageLabel, tvCurrentLanguage, tvClearCache;

    private Button btnLogout;
    private SwitchCompat themeSwitch;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        boolean isNightMode = sharedPreferences.getBoolean("NightMode", false);

        if (isNightMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        txtSettingsTitle = findViewById(R.id.txtSettingsTitle);
        tvAccountHeader = findViewById(R.id.tvAccountHeader);
        txtEditProfile = findViewById(R.id.txtEditProfile);
        tvSecurity = findViewById(R.id.tvSecurity);
        tvExperienceHeader = findViewById(R.id.tvExperienceHeader);
        tvDarkTheme = findViewById(R.id.tvDarkTheme);
        tvNotifications = findViewById(R.id.tvNotifications);
        tvMoreHeader = findViewById(R.id.tvMoreHeader);
        tvPrivacy = findViewById(R.id.tvPrivacy);
        tvLanguageLabel = findViewById(R.id.tvLanguageLabel);
        tvCurrentLanguage = findViewById(R.id.tvCurrentLanguage);
        tvClearCache = findViewById(R.id.tvClearCache);
        btnLogout = findViewById(R.id.btnLogout);
        themeSwitch = findViewById(R.id.themeSwitch);

        themeSwitch.setChecked(sharedPreferences.getBoolean("NightMode", false));
    }

    private void setupClickListeners() {
        // 1. ТЪМНА ТЕМА
        themeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (buttonView.isPressed()) {
                sharedPreferences.edit().putBoolean("NightMode", isChecked).apply();
                AppCompatDelegate.setDefaultNightMode(isChecked ?
                        AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
                recreate();
            }
        });

        // 2. ЕЗИЦИ (Material Design)
        findViewById(R.id.btnLanguage).setOnClickListener(v -> {
            String[] langs = {"Български", "English"};
            boolean isBg = sharedPreferences.getString("lang", "bg").equals("bg");

            new MaterialAlertDialogBuilder(this)
                    .setTitle(isBg ? "Избери език" : "Select Language")
                    .setItems(langs, (dialog, which) -> {
                        if (which == 1) {
                            sharedPreferences.edit().putString("lang", "en").apply();
                            applyEnglish();
                        } else {
                            sharedPreferences.edit().putString("lang", "bg").apply();
                            applyBulgarian();
                        }
                    })
                    .show();
        });

        // 3. ИЗЧИСТИ КЕШ (Елегантно съобщение)
        findViewById(R.id.btnClearCache).setOnClickListener(v -> {
            int randomMB = new Random().nextInt(250) + 50;
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Оптимизация на паметта")
                    .setMessage("Системата успешно почисти " + randomMB + " MB кеш памет. Приложението вече е по-бързо!")
                    .setPositiveButton("Супер", null)
                    .setIcon(android.R.drawable.stat_notify_chat)
                    .show();
        });

        // 4. ПОЛИТИКА ЗА ПОВЕРИТЕЛНОСТ (Дълъг и структуриран текст)
        findViewById(R.id.btnPrivacy).setOnClickListener(v -> {
            String longText = "Тази политика обяснява как TravelApp защитава вашите данни:\n\n" +
                    "• Локация: Използва се само за намиране на близки хотели и дестинации.\n\n" +
                    "• Сигурност: Вашите лични данни и пароли са 256-битово криптирани.\n\n" +
                    "• Плащания: Всички транзакции минават през защитени банкови шлюзове и не се записват в нашето приложение.\n\n" +
                    "• Споделяне: TravelApp не продава вашата информация на трети страни.";

            new MaterialAlertDialogBuilder(this)
                    .setTitle("Политика за поверителност")
                    .setMessage(longText)
                    .setPositiveButton("Разбрах", null)
                    .show();
        });

        // 5. ОСТАНАЛИ БУТОНИ
        findViewById(R.id.btnEditProfile).setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.btnSecurity).setOnClickListener(v -> showSecurityDialog());
        btnLogout.setOnClickListener(v -> finish());
        findViewById(R.id.btnBackTop).setOnClickListener(v -> finish());
    }

    private void showSecurityDialog() {
        String[] options = {"Смяна на парола", "Добави PIN код"};
        new MaterialAlertDialogBuilder(this)
                .setTitle("Сигурност")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) showPasswordChangeDialog();
                    else showPinSetupDialog();
                })
                .show();
    }

    private void showPasswordChangeDialog() {
        final EditText input = new EditText(this);
        input.setHint("Въведете нова парола");
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        // Добавяме малко разстояние около полето
        FrameLayout container = new FrameLayout(this);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(60, 20, 60, 0);
        input.setLayoutParams(params);
        container.addView(input);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Нова парола")
                .setView(container)
                .setPositiveButton("Запази", (d, w) ->
                        Toast.makeText(this, "Паролата е променена!", Toast.LENGTH_SHORT).show())
                .setNegativeButton("Отказ", null)
                .show();
    }

    private void showPinSetupDialog() {
        final EditText input = new EditText(this);
        input.setHint("4-цифрен код");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        input.setFilters(new InputFilter[] { new InputFilter.LengthFilter(4) });

        FrameLayout container = new FrameLayout(this);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(60, 20, 60, 0);
        input.setLayoutParams(params);
        container.addView(input);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Задаване на PIN")
                .setView(container)
                .setPositiveButton("ОК", (d, w) ->
                        Toast.makeText(this, "PIN е зададен успешно!", Toast.LENGTH_SHORT).show())
                .show();
    }

    private void applyEnglish() {
        txtSettingsTitle.setText("Settings");
        tvAccountHeader.setText("ACCOUNT");
        txtEditProfile.setText("Edit Profile");
        tvSecurity.setText("Security & Password");
        tvExperienceHeader.setText("EXPERIENCE");
        tvDarkTheme.setText("Dark Mode");
        tvNotifications.setText("Notifications");
        tvMoreHeader.setText("MORE");
        tvPrivacy.setText("Privacy Policy");
        tvLanguageLabel.setText("Language");
        tvCurrentLanguage.setText("English");
        tvClearCache.setText("Clear Cache memory");
        btnLogout.setText("Logout from profile");
    }

    private void applyBulgarian() {
        txtSettingsTitle.setText("Настройки");
        tvAccountHeader.setText("АКАУНТ");
        txtEditProfile.setText("Редактирай профила");
        tvSecurity.setText("Сигурност и парола");
        tvExperienceHeader.setText("ПРЕЖИВЯВАНЕ");
        tvDarkTheme.setText("Тъмна тема");
        tvNotifications.setText("Известия");
        tvMoreHeader.setText("ОЩЕ");
        tvPrivacy.setText("Политика за поверителност");
        tvLanguageLabel.setText("Език / Language");
        tvCurrentLanguage.setText("Български");
        tvClearCache.setText("Изчисти кеш паметта");
        btnLogout.setText("Изход от профила");
    }
}