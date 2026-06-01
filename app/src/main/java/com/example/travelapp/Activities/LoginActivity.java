package com.example.travelapp.Activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.travelapp.R;
import java.util.regex.Pattern;

public class LoginActivity extends AppCompatActivity {

    private EditText emailEt, passwordEt;
    private Button loginBtn;
    private TextView forgotPassTv;
    private CheckBox rememberMeCb;
    private boolean isPasswordVisible = false;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initView();

        // 1. Логика за "Окото" (Показване/Скриване на парола)
        passwordEt.setOnTouchListener((v, event) -> {
            final int DRAWABLE_RIGHT = 2;
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (passwordEt.getCompoundDrawables()[DRAWABLE_RIGHT] != null) {
                    if (event.getRawX() >= (passwordEt.getRight() - passwordEt.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                        if (isPasswordVisible) {
                            passwordEt.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                            isPasswordVisible = false;
                            passwordEt.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.ic_menu_view, 0);
                        } else {
                            passwordEt.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                            isPasswordVisible = true;
                            passwordEt.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.ic_menu_close_clear_cancel, 0);
                        }
                        passwordEt.setSelection(passwordEt.getText().length());
                        return true;
                    }
                }
            }
            return false;
        });

        // 2. Логика за бутона ВХОД с тежка валидация
        loginBtn.setOnClickListener(v -> {
            String email = emailEt.getText().toString().trim();
            String password = passwordEt.getText().toString().trim();

            // Проверка за Имейл
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailEt.setError("Въведете валиден имейл адрес!");
                emailEt.requestFocus();
                return;
            }

            // ПАТЕРН ЗА СИЛНА ПАРОЛА:
            // Поне 1 главна буква, 1 малка буква, 1 цифра, 1 специален символ (@#$%), минимум 8 знака
            String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
            Pattern pattern = Pattern.compile(passwordRegex);

            if (password.isEmpty()) {
                passwordEt.setError("Паролата е задължителна!");
                passwordEt.requestFocus();
            } else if (!pattern.matcher(password).matches()) {
                passwordEt.setError("Паролата трябва да е над 8 символа, да съдържа главна буква, цифра и символ (напр. @)!");
                passwordEt.requestFocus();
            } else {
                // Ако всичко е наред
                Toast.makeText(this, "Успешен вход!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // 3. Забравена парола
        // 4. Логика за "Забравена парола" чрез изскачащ прозорец
        forgotPassTv.setOnClickListener(v -> {
            // Създаваме строител на диалози
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
            builder.setTitle("Забравена парола");
            builder.setMessage("Въведете имейла си, за да изпратим инструкции за възстановяване:");

            // Създаваме текстово поле, което да сложим в прозореца
            final EditText input = new EditText(this);
            input.setHint("yourname@mail.com");
            input.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);

            // Добавяме малко отстояние (padding) на полето
            input.setPadding(50, 40, 50, 40);
            builder.setView(input);

            // Бутон за потвърждение
            builder.setPositiveButton("Изпрати", (dialog, which) -> {
                String resetEmail = input.getText().toString().trim();
                if (android.util.Patterns.EMAIL_ADDRESS.matcher(resetEmail).matches()) {
                    Toast.makeText(this, "Линк за възстановяване е изпратен на: " + resetEmail, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "Моля, въведете валиден имейл!", Toast.LENGTH_SHORT).show();
                }
            });

            // Бутон за отказ
            builder.setNegativeButton("Отказ", (dialog, which) -> dialog.cancel());

            builder.show();
        });

        // Намираме текста по ID
        // 1. Намираме текста в XML-а на Login екрана
        TextView signUpTv = findViewById(R.id.signUpTv);

// 2. Слагаме му "слушалка" за клик
        signUpTv.setOnClickListener(v -> {
            // Създаваме Intent (намерение) да отидем от Login към SignUp
            Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
    }

    private void initView() {
        emailEt = findViewById(R.id.emailEt);
        passwordEt = findViewById(R.id.passwordEt);
        loginBtn = findViewById(R.id.loginBtn);
        forgotPassTv = findViewById(R.id.forgotPassTv);
        rememberMeCb = findViewById(R.id.rememberMeCb);
    }
}