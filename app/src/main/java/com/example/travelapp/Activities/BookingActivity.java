package com.example.travelapp.Activities;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.travelapp.R;
import java.util.regex.Pattern;

public class BookingActivity extends AppCompatActivity {

    private EditText etGivenNames, etLastName, etDob, etNationality, etEmail, etPhone;
    private EditText etCardNumber, etExpiry, etCvv;
    private RadioGroup paymentGroup;
    private RadioButton radioCreditCard;
    private LinearLayout layoutCardDetails;
    private Button btnPay;
    private View btnOpenMyBookings;

    // Данни за полета, предадени от предишния екран
    private String fromCity, toCity, flightTime;

    private final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Zа-яА-Я\\s]{2,30}$");
    private final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private final Pattern PHONE_PATTERN = Pattern.compile("^[0-9+]{8,15}$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        // Вземаме данните за полета от Intent (ако са пратени)
        fromCity = getIntent().getStringExtra("fromCity");
        toCity = getIntent().getStringExtra("toCity");
        flightTime = getIntent().getStringExtra("flightTime");

        initView();
        setupValidators();
        setupLogic();
    }

    private void initView() {
        etGivenNames = findViewById(R.id.etGivenNames);
        etLastName = findViewById(R.id.etLastName);
        etDob = findViewById(R.id.etDob);
        etNationality = findViewById(R.id.etNationality);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        paymentGroup = findViewById(R.id.radioGroupPayment);
        radioCreditCard = findViewById(R.id.payCreditCard);
        layoutCardDetails = findViewById(R.id.layoutCardDetails);
        etCardNumber = findViewById(R.id.etCardNumber);
        etExpiry = findViewById(R.id.etExpiry);
        etCvv = findViewById(R.id.etCvv);
        btnPay = findViewById(R.id.btnFinalPay);
        btnOpenMyBookings = findViewById(R.id.btnOpenMyBookings);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void setupValidators() {
        etGivenNames.addTextChangedListener(createWatcher(etGivenNames, NAME_PATTERN, "Само букви"));
        etLastName.addTextChangedListener(createWatcher(etLastName, NAME_PATTERN, "Само букви"));
        etEmail.addTextChangedListener(createWatcher(etEmail, EMAIL_PATTERN, "Невалиден имейл"));
        etPhone.addTextChangedListener(createWatcher(etPhone, PHONE_PATTERN, "Невалиден телефон"));
    }

    private TextWatcher createWatcher(EditText et, Pattern pattern, String errorMsg) {
        return new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                if (!pattern.matcher(s.toString()).matches()) {
                    et.setError(errorMsg);
                } else {
                    et.setError(null);
                }
            }
        };
    }

    private void setupLogic() {
        paymentGroup.setOnCheckedChangeListener((group, checkedId) -> {
            layoutCardDetails.setVisibility(checkedId == R.id.payCreditCard ? View.VISIBLE : View.GONE);
        });

        // Бутон за отваряне на "Моите Резервации"
        btnOpenMyBookings.setOnClickListener(v -> showMyBookingsDialog());

        // Бутон за финално плащане
        btnPay.setOnClickListener(v -> {
            if (validateAll()) {
                saveBookingData(); // Записваме правилните данни
                showCustomSuccessDialog("Вашите билети са резервирани успешно.\nПриятен полет!", true);
            }
        });
    }

    private void saveBookingData() {
        // Имената на пътника
        String fullName = etGivenNames.getText().toString().trim() + " " + etLastName.getText().toString().trim();

        // Ако Intent-ът е празен (за тест), слагаме временни стойности
        String route = (fromCity != null ? fromCity : "Sofia") + " -> " + (toCity != null ? toCity : "Tokyo");
        String time = (flightTime != null ? flightTime : "10:30 AM");

        String finalDetails = "Маршрут: " + route + "\nЧас: " + time;

        SharedPreferences sp = getSharedPreferences("MyTravelApp", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("last_booking_name", fullName);
        editor.putString("last_booking_details", finalDetails);
        editor.apply();
    }

    private void showMyBookingsDialog() {
        SharedPreferences sp = getSharedPreferences("MyTravelApp", MODE_PRIVATE);
        String name = sp.getString("last_booking_name", "Няма записи");
        String info = sp.getString("last_booking_details", "Архивът е празен");

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("🎫 Моите Резервации");
        builder.setMessage("Пътник: " + name + "\n\nДетайли:\n" + info);
        builder.setPositiveButton("ЗАТВОРИ", null);
        builder.show();
    }

    private boolean validateAll() {
        if (!validateField(etGivenNames, NAME_PATTERN, "Въведете име")) return false;
        if (!validateField(etLastName, NAME_PATTERN, "Въведете фамилия")) return false;
        if (etDob.getText().toString().isEmpty()) { showErrorDialog("Въведете дата"); return false; }
        if (!validateField(etEmail, EMAIL_PATTERN, "Невалиден имейл")) return false;
        if (!validateField(etPhone, PHONE_PATTERN, "Невалиден телефон")) return false;

        if (paymentGroup.getCheckedRadioButtonId() == -1) {
            showErrorDialog("Изберете метод на плащане");
            return false;
        }

        if (radioCreditCard.isChecked()) {
            if (etCardNumber.getText().length() < 16) { showErrorDialog("Невалидна карта"); return false; }
            if (etCvv.getText().length() < 3) { showErrorDialog("Невалиден CVV"); return false; }
        }
        return true;
    }

    private boolean validateField(EditText et, Pattern pattern, String errorMsg) {
        String content = et.getText().toString().trim();
        if (!pattern.matcher(content).matches()) {
            showErrorDialog(errorMsg);
            et.requestFocus();
            return false;
        }
        return true;
    }

    private void showCustomSuccessDialog(String message, boolean isSuccess) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View layoutView = getLayoutInflater().inflate(R.layout.layout_success_dialog, null);
        builder.setView(layoutView);

        TextView msgText = layoutView.findViewById(R.id.dialogMessage);
        if (msgText != null) msgText.setText(message);

        final AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
        dialog.show();

        new Handler().postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
                if (isSuccess) finish();
            }
        }, 3500);
    }

    private void showErrorDialog(String message) {
        new AlertDialog.Builder(this).setMessage(message).setPositiveButton("ОК", null).show();
    }
}