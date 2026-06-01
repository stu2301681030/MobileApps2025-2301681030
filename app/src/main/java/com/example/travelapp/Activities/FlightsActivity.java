package com.example.travelapp.Activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.Adapters.FlightAdapter;
import com.example.travelapp.Domains.FlightDomain;
import com.example.travelapp.R;
import com.google.android.material.datepicker.MaterialDatePicker;

import java.util.ArrayList;

public class FlightsActivity extends AppCompatActivity {

    private TextView txtFrom, txtTo, txtDates, txtPassengers;
    private View layoutLoading;
    private RecyclerView recyclerResults;
    private Button btnSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Увери се, че името на файла е activity_flights или activity_flight спрямо твоя проект
        setContentView(R.layout.activity_flights);

        initView();
        setupClickListeners();
    }

    private void initView() {
        txtFrom = findViewById(R.id.txtLeavingFrom);
        txtTo = findViewById(R.id.txtGoingTo);
        txtDates = findViewById(R.id.txtDates);
        txtPassengers = findViewById(R.id.txtPassengers);
        layoutLoading = findViewById(R.id.layoutLoading);
        recyclerResults = findViewById(R.id.recyclerFlightResults);
        btnSearch = findViewById(R.id.btnSearchFlights);

        recyclerResults.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupClickListeners() {
        txtFrom.setOnClickListener(v -> showCountryPicker("Отпътуване от", txtFrom));
        txtTo.setOnClickListener(v -> showCountryPicker("Дестинация до", txtTo));
        txtPassengers.setOnClickListener(v -> showPassengerPicker());

        txtDates.setOnClickListener(v -> {
            MaterialDatePicker<Pair<Long, Long>> picker = MaterialDatePicker.Builder.dateRangePicker()
                    .setTitleText("Изберете дати")
                    .build();
            picker.show(getSupportFragmentManager(), "DATE_PICKER");
            picker.addOnPositiveButtonClickListener(selection -> txtDates.setText(picker.getHeaderText()));
        });

        // ЛОГИКА ЗА ПРОВЕРКА (VALIDATION) С ИЗКАЧАЩ ПРОЗОРЕЦ
        btnSearch.setOnClickListener(v -> {
            String from = txtFrom.getText().toString().trim();
            String to = txtTo.getText().toString().trim();
            String dates = txtDates.getText().toString().trim();
            String passengers = txtPassengers.getText().toString().trim();

            if (from.isEmpty() || from.equals("Leaving from")) {
                showAutoDismissDialog("Моля, изберете начална точка!");
                return;
            }

            if (to.isEmpty() || to.equals("Going to")) {
                showAutoDismissDialog("Моля, изберете дестинация!");
                return;
            }

            if (dates.isEmpty() || dates.equals("Dates") || dates.equals("Select Dates")) {
                showAutoDismissDialog("Моля, изберете дати на пътуване!");
                return;
            }

            if (passengers.isEmpty() || passengers.equals("Passengers")) {
                showAutoDismissDialog("Моля, изберете брой пътници и класа!");
                return;
            }

            performSearch();
        });
    }

    // Метод за малко изскачащо прозорече, което изчезва само
    private void showAutoDismissDialog(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(message);
        builder.setCancelable(true);

        final AlertDialog dialog = builder.create();
        dialog.show();

        // Затваряне след 2 секунди
        new Handler().postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        }, 2000);
    }

    private void performSearch() {
        layoutLoading.setVisibility(View.VISIBLE);
        recyclerResults.setVisibility(View.GONE);

        new Handler().postDelayed(() -> {
            layoutLoading.setVisibility(View.GONE);
            recyclerResults.setVisibility(View.VISIBLE);

            recyclerResults.setAlpha(0f);
            recyclerResults.animate().alpha(1f).setDuration(500).start();

            initFlightList();
            Toast.makeText(FlightsActivity.this, "Намерихме най-добрите оферти!", Toast.LENGTH_SHORT).show();
        }, 2000);
    }

    private void showPassengerPicker() {
        String[] types = {"1 Възрастен, Икономична", "2 Възрастни, Икономична", "1 Възрастен, Бизнес", "Семейство, Икономична"};
        new AlertDialog.Builder(this)
                .setTitle("Изберете пътници и класа")
                .setItems(types, (dialog, which) -> txtPassengers.setText(types[which]))
                .show();
    }

    private void showCountryPicker(String title, TextView targetView) {
        String[] locations = {"Манила, PH", "Сеул, KR", "Токио, JP", "Сингапур, SG", "София, BG"};
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setItems(locations, (dialog, which) -> targetView.setText(locations[which]))
                .show();
    }

    private void initFlightList() {
        ArrayList<FlightDomain> flightList = new ArrayList<>();
        flightList.add(new FlightDomain("Cebu Pacific", "06:50 AM", "12:25 PM", 698.0, "logo_cebu"));
        flightList.add(new FlightDomain("Philippine Airlines", "11:30 AM", "04:45 PM", 850.0, "logo_pal"));
        flightList.add(new FlightDomain("AirAsia", "02:15 PM", "07:10 PM", 540.0, "logo_airasia"));

        FlightAdapter adapter = new FlightAdapter(flightList);
        recyclerResults.setAdapter(adapter);
    }
}