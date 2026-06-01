package com.example.travelapp.Activities;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelapp.R;

import java.util.Calendar;

public class FinalRegistrationActivity extends AppCompatActivity {

    private Spinner spinnerPeople, spinnerHotels, spinnerPayment, spinnerDestination;
    private LinearLayout layoutCardInfo;
    private EditText etFullName, etEmail, etPhone, etDate, etNotes;
    private CheckBox cbTerms;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_final_registration);

        initView();

        // --- НОВО: Приемане на Промо код от предишния екран ---
        String promoCode = getIntent().getStringExtra("promo_code");
        if (promoCode != null) {
            etNotes.setText("Приложен промо код: " + promoCode);
            Toast.makeText(this, "Промо кодът е приложен успешно!", Toast.LENGTH_SHORT).show();
        }

        setupSpinners();
        setupDatePicker();

        spinnerPayment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 1) {
                    layoutCardInfo.setVisibility(View.VISIBLE);
                } else {
                    layoutCardInfo.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnConfirm.setOnClickListener(v -> {
            if (validateFields()) {
                showSuccessDialog();
            }
        });
    }

    private void initView() {
        spinnerPeople = findViewById(R.id.spinnerPeople);
        spinnerHotels = findViewById(R.id.spinnerHotels);
        spinnerPayment = findViewById(R.id.spinnerPayment);
        spinnerDestination = findViewById(R.id.spinnerDestination);
        layoutCardInfo = findViewById(R.id.layoutCardInfo);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etDate = findViewById(R.id.etDate);
        etNotes = findViewById(R.id.etNotes);
        cbTerms = findViewById(R.id.cbTerms);
        btnConfirm = findViewById(R.id.btnConfirm);
    }

    private void setupDatePicker() {
        etDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(FinalRegistrationActivity.this,
                    (view, year1, month1, dayOfMonth) -> {
                        String date = dayOfMonth + "/" + (month1 + 1) + "/" + year1;
                        etDate.setText(date);
                    }, year, month, day);
            datePickerDialog.show();
        });
    }

    private void setupSpinners() {
        String[] destinations = {"Маями Бийч", "Лувъра", "Колизеум", "Пустинята Гоби", "Боровец"};
        ArrayAdapter<String> adapterDest = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, destinations);
        spinnerDestination.setAdapter(adapterDest);

        String[] people = {"1 човек", "2 души", "3 души", "4+ души"};
        spinnerPeople.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, people));

        String[] hotels = {"Luxury Plaza", "Grand Resort", "Beach House", "Mountain View"};
        spinnerHotels.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, hotels));

        String[] payments = {"В брой", "С карта"};
        spinnerPayment.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, payments));
    }

    private boolean validateFields() {
        if (spinnerPayment.getSelectedItemPosition() == 1) {
            EditText etCardNumber = findViewById(R.id.etCardNumber);
            EditText etCardCVV = findViewById(R.id.etCardCVV);
            EditText etCardExpiry = findViewById(R.id.etCardExpiry);

            if (etCardNumber.getText().toString().length() < 16) {
                Toast.makeText(this, "Номерът на картата трябва да е 16 цифри!", Toast.LENGTH_SHORT).show();
                return false;
            }
            if (etCardCVV.getText().toString().length() < 3) {
                Toast.makeText(this, "CVV трябва да е 3 цифри!", Toast.LENGTH_SHORT).show();
                return false;
            }
            if (etCardExpiry.getText().toString().length() < 4) {
                Toast.makeText(this, "Валидността трябва да е 4 цифри (MMYY)!", Toast.LENGTH_SHORT).show();
                return false;
            }
        }
        if (etFullName.getText().toString().isEmpty()) {
            Toast.makeText(this, "Моля, въведете име!", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (etDate.getText().toString().isEmpty()) {
            Toast.makeText(this, "Моля, изберете дата!", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!cbTerms.isChecked()) {
            Toast.makeText(this, "Трябва да приемете условията!", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_success);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        String selectedDest = spinnerDestination.getSelectedItem().toString();
        TextView tvMessage = dialog.findViewById(R.id.tvSuccessMessage);
        if (tvMessage != null) {
            tvMessage.setText("Успешно направихте своята резервация за " + selectedDest + "!");
        }

        Button btnOk = dialog.findViewById(R.id.btnOk);
        btnOk.setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        dialog.show();
    }
}