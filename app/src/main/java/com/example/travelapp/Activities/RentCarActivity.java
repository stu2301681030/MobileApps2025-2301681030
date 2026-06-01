package com.example.travelapp.Activities;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.travelapp.Adapters.CarAdapter;
import com.example.travelapp.Models.Car;
import com.example.travelapp.R;
import java.util.ArrayList;
import java.util.List;

public class RentCarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rent_car);

        findViewById(R.id.btnBackCars).setOnClickListener(v -> finish());

        RecyclerView rvCars = findViewById(R.id.rvCars);
        rvCars.setLayoutManager(new LinearLayoutManager(this));

        List<Car> carList = new ArrayList<>();

        // Кола 1
        carList.add(new Car("Toyota Corolla", "Компактна кола", 27.0, 5, 2, 4,
                R.drawable.toyota, "2.9/5", "9", "ACE Rent a Car", R.drawable.ace, true));

        // Кола 2
        carList.add(new Car("Nissan Rogue", "Компактен SUV", 43.0, 5, 3, 4,
                R.drawable.nissan, "4.8/5", "156", "Hertz Global", R.drawable.heartz_logo, false));

        // Кола 3
        carList.add(new Car("Hyundai Venue", "Малък SUV", 98.0, 5, 2, 4,
                R.drawable.hyundai, "3.5/5", "42", "Local Budget", R.drawable.budget_logo, true));

        // Кола 4
        carList.add(new Car("Chevrolet Spark", "Мини кола", 46.0, 4, 1, 4,
                R.drawable.chevrolet, "4.2/5", "88", "Enterprise", R.drawable.enterprise_logog, true));

        rvCars.setAdapter(new CarAdapter(carList));
    }
}