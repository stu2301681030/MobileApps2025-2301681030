package com.example.travelapp.Activities;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.travelapp.R;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 1. Инициализиране на прогрес бара и стартиране на анимацията
        ProgressBar progressBar = findViewById(R.id.profileProgressBar);
        animateProgressBar(progressBar);

        // 2. Инициализиране на основните бутони и панели
        RelativeLayout btnPersonalData = findViewById(R.id.btnPersonalData);
        RelativeLayout btnSecurity = findViewById(R.id.btnSecurity);
        RelativeLayout btnLogout = findViewById(R.id.btnLogout);
        ImageView btnHome = findViewById(R.id.btnHome);

        LinearLayout expandablePersonal = findViewById(R.id.expandablePersonalData);
        LinearLayout expandableSecurity = findViewById(R.id.expandableSecurity);

        // 3. Инициализиране на полетата и бутоните ВЪТРЕ в падащите менюта
        EditText etName = findViewById(R.id.etName);
        Button btnSavePersonal = findViewById(R.id.btnSavePersonal);
        Button btnSaveSecurity = findViewById(R.id.btnSaveSecurity);

        // --- ЛОГИКА ЗА ПАДАЩИТЕ МЕНЮТА ---

        btnPersonalData.setOnClickListener(v -> {
            if (expandablePersonal.getVisibility() == View.GONE) {
                expandablePersonal.setVisibility(View.VISIBLE);
                expandableSecurity.setVisibility(View.GONE);
            } else {
                expandablePersonal.setVisibility(View.GONE);
            }
        });

        btnSecurity.setOnClickListener(v -> {
            if (expandableSecurity.getVisibility() == View.GONE) {
                expandableSecurity.setVisibility(View.VISIBLE);
                expandablePersonal.setVisibility(View.GONE);
            } else {
                expandableSecurity.setVisibility(View.GONE);
            }
        });

        // --- ЛОГИКА ЗА БУТОНИТЕ ЗА ЗАПАЗВАНЕ ---

        // Бутон "Запази промените" в Лични данни
        btnSavePersonal.setOnClickListener(v -> {
            String name = etName.getText().toString();
            // Показваме съобщение с името на потребителя
            Toast.makeText(this, "Вие успешно променихте данните на: " + name, Toast.LENGTH_LONG).show();
            // Скриваме менюто след успешна промяна
            expandablePersonal.setVisibility(View.GONE);
        });

        // Бутон "Обнови защитата" в Сигурност
        btnSaveSecurity.setOnClickListener(v -> {
            Toast.makeText(this, "Сигурността беше успешно актуализирана!", Toast.LENGTH_LONG).show();
            // Скриваме менюто след успешна промяна
            expandableSecurity.setVisibility(View.GONE);
        });

        // --- ДРУГИ БУТОНИ ---

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Излизане...", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnHome.setOnClickListener(v -> finish());
    }

    // Метод за плавна анимация на прогрес бара
    private void animateProgressBar(ProgressBar pb) {
        if (pb != null) {
            ObjectAnimator animation = ObjectAnimator.ofInt(pb, "progress", 0, 85);
            animation.setDuration(2000); // 2 секунди
            animation.setInterpolator(new DecelerateInterpolator());
            animation.start();
        }
    }
}