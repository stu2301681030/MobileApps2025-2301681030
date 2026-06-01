package com.example.travelapp.Activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.travelapp.R;
import com.google.android.material.textfield.TextInputLayout;

public class SignUpActivity extends AppCompatActivity {

    private EditText emailEt, passEt, rePassEt;
    private TextInputLayout emailLayout, passLayout, rePassLayout;
    private Button signUpBtn;
    private LinearLayout addPhotoBtn;
    private ImageView backBtn;
    private TextView addPhotoTv;
    private ImageView qrCodeIv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        initView();

        // --- ЛОГИКА ЗА DEEP LINK (СКАНИРАНЕ ОТ ВЪНШНА КАМЕРА) ---
        Intent intent = getIntent();
        if (intent != null && Intent.ACTION_VIEW.equals(intent.getAction())) {
            Uri data = intent.getData();
            if (data != null) {
                String scannedEmail = data.getQueryParameter("email");
                if (scannedEmail != null) {
                    emailEt.setText(scannedEmail);
                    showSuccessDialog(scannedEmail);
                }
            }
        }

        backBtn.setOnClickListener(v -> {
            finish(); // Това просто затваря SignUpActivity и те връща там, откъдето си дошъл
        });

        // Избор на аватар
        addPhotoBtn.setOnClickListener(v -> {
            String[] options = {"🌍 Пътешественик", "✈️ Пилот", "📸 Фотограф"};
            new AlertDialog.Builder(this)
                    .setTitle("Избери профил")
                    .setItems(options, (dialog, which) -> {
                        addPhotoTv.setText("Избрано: " + options[which]);
                        addPhotoTv.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark));
                    }).show();
        });

        signUpBtn.setOnClickListener(v -> validateFields());
    }

    private void showSuccessDialog(String email) {
        new AlertDialog.Builder(this)
                .setTitle("🌍 Успешно сканиране!")
                .setMessage("Добре дошъл! Имейлът " + email + " е попълнен автоматично.")
                .setPositiveButton("Благодаря!", null)
                .show();
    }

    private void validateFields() {
        emailLayout.setError(null);
        String email = emailEt.getText().toString().trim();
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError("Въведете валиден имейл!");
            return;
        }
        Toast.makeText(this, "Успешна регистрация!", Toast.LENGTH_SHORT).show();
    }

    private void initView() {
        emailEt = findViewById(R.id.emailEtSignUp);
        passEt = findViewById(R.id.passwordEtSignUp);
        rePassEt = findViewById(R.id.rePasswordEtSignUp);
        emailLayout = findViewById(R.id.emailLayoutSignUp);
        passLayout = findViewById(R.id.passwordLayoutSignUp);
        rePassLayout = findViewById(R.id.rePasswordLayoutSignUp);
        signUpBtn = findViewById(R.id.signUpBtn);
        addPhotoBtn = findViewById(R.id.addPhotoBtn);
        addPhotoTv = findViewById(R.id.addPhotoTv);
        backBtn = findViewById(R.id.backBtn);
    }
}