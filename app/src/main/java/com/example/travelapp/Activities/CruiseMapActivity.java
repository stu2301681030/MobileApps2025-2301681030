package com.example.travelapp.Activities;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.travelapp.Database.AppDatabase;
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;

public class CruiseMapActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cruise_map);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Настройка на корабите
        setupShipButton(R.id.btnShipMed, "Средиземноморска магия", R.drawable.cruise_med, "$1200", "Италия и Гърция");
        setupShipButton(R.id.btnShipCaribbean, "Карибски рай", R.drawable.cruise_carib, "$1500", "Бахами");
        setupShipButton(R.id.btnShipNorth, "Норвежки фиорди", R.drawable.norway, "$1800", "Норвегия");
        setupShipButton(R.id.btnShipAsia, "Азиатско чудо", R.drawable.azia, "$2100", "Япония");
        setupShipButton(R.id.btnShipDubai, "Дубай Лукс", R.drawable.dubai, "$1700", "ОАЕ");
        setupShipButton(R.id.btnShipOz, "Сидни изследовател", R.drawable.austr, "$2500", "Австралия");
    }

    private void setupShipButton(int resId, String title, int img, String price, String route) {
        View btn = findViewById(resId);
        if (btn != null) {
            btn.setOnClickListener(v -> showPreview(title, img, price, route));
        }
    }

    // ПЪРВИ ДИАЛОГ (Preview)
    private void showPreview(String title, int img, String price, String route) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_cruise_preview);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        TextView tvTitle = dialog.findViewById(R.id.tvCruiseTitle);
        ImageView ivThumb = dialog.findViewById(R.id.ivCruiseThumb);
        Button btnLike = dialog.findViewById(R.id.btnCruiseLike);
        Button btnDetails = dialog.findViewById(R.id.btnCruiseBook);

        tvTitle.setText(title);
        ivThumb.setImageResource(img);

        // ВРЪЗКА С ROOM
        AppDatabase db = AppDatabase.getInstance(this);

        // Проверка дали вече е харесан
        if (db.favoriteDao().isFavorite(title)) {
            btnLike.setText("❤ ХАРЕСАНО");
        }

        btnLike.setOnClickListener(v -> {
            if (!db.favoriteDao().isFavorite(title)) {
                // CREATE: Добавяне в Room
                // Използваме името на ресурса като String за pic, за да съвпада с твоя адаптер
                String imgName = getResources().getResourceEntryName(img);

                PopularDomain newItem = new PopularDomain(
                        title, route, "7 нощувки • All Inclusive",
                        0, true, 4.9, imgName, imgName, true,
                        Integer.parseInt(price.replace("$", "")), "Круизи"
                );

                db.favoriteDao().insertFavorite(newItem);
                btnLike.setText("❤ ХАРЕСАНО");
                Toast.makeText(this, title + " е добавен в Room база данни!", Toast.LENGTH_SHORT).show();
            } else {
                // DELETE: Премахване от Room (ако се натисне пак)
                db.favoriteDao().deleteByTitle(title);
                btnLike.setText("❤ Харесва ми");
                Toast.makeText(this, "Премахнато!", Toast.LENGTH_SHORT).show();
            }
        });

        btnDetails.setOnClickListener(v -> {
            dialog.dismiss();
            showFullDetails(title, price, route);
        });

        dialog.show();
    }

    private void showFullDetails(String title, String price, String route) {
        Dialog fullDialog = new Dialog(this);
        fullDialog.setContentView(R.layout.dialog_cruise_full_details);
        fullDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        TextView tvFullTitle = fullDialog.findViewById(R.id.tvFullTitle);
        TextView tvFullDesc = fullDialog.findViewById(R.id.tvFullDesc);
        TextView tvFullPrice = fullDialog.findViewById(R.id.tvFullPrice);
        Button btnClose = fullDialog.findViewById(R.id.btnCloseFull);

        tvFullTitle.setText(title);
        tvFullPrice.setText("Цена: " + price);
        tvFullDesc.setText("Това незабравимо пътешествие до " + route + " включва луксозно настаняване, All Inclusive изхранване и ежедневни забавления.");

        btnClose.setOnClickListener(v -> fullDialog.dismiss());
        fullDialog.show();
    }
}