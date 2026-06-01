package com.example.travelapp.Adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.Models.Car;
import com.example.travelapp.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.ViewHolder> {
    private List<Car> carList;

    public CarAdapter(List<Car> carList) { this.carList = carList; }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_car, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Car car = carList.get(position);
        holder.tvTitle.setText(car.getTitle());
        holder.tvPrice.setText("From $" + car.getPricePerDay() + " /day");
        holder.ivCar.setImageResource(car.getImageResId());

        holder.btnBookNow.setOnClickListener(v -> {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(v.getContext());
            View sheetView = LayoutInflater.from(v.getContext()).inflate(R.layout.layout_book_now_sheet, null);

            TextView total = sheetView.findViewById(R.id.tvSheetTotal);
            total.setText("$" + (car.getPricePerDay() * 7));

            sheetView.findViewById(R.id.btnSheetConfirm).setOnClickListener(view -> {
                bottomSheetDialog.dismiss();
                showBookingForm(v.getContext(), car);
            });
            bottomSheetDialog.setContentView(sheetView);
            bottomSheetDialog.show();
        });
    }

    private void showBookingForm(Context context, Car car) {
        BottomSheetDialog formDialog = new BottomSheetDialog(context);
        View formView = LayoutInflater.from(context).inflate(R.layout.dialog_car_booking_form, null);
        formDialog.setContentView(formView);

        EditText etFirst = formView.findViewById(R.id.etFirstName);
        EditText etLast = formView.findViewById(R.id.etLastName);
        EditText etExpiry = formView.findViewById(R.id.etExpiry);
        EditText etCard = formView.findViewById(R.id.etCardNumber);
        EditText etCVV = formView.findViewById(R.id.etCVV);
        RadioGroup rgPayment = formView.findViewById(R.id.rgPaymentMethod);
        LinearLayout layoutCard = formView.findViewById(R.id.layoutCardDetails);
        ImageView ivSave = formView.findViewById(R.id.ivSaveData);

        // 1. Автоматично "/" за датата MM/YY
        etExpiry.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (before == 0 && s.length() == 2) {
                    etExpiry.append("/");
                }
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 2. Логика за иконата за запаметяване
        final boolean[] isSaved = {false};
        ivSave.setOnClickListener(v -> {
            isSaved[0] = !isSaved[0];
            ivSave.setImageResource(isSaved[0] ?
                    android.R.drawable.checkbox_on_background :
                    android.R.drawable.checkbox_off_background);
            if(isSaved[0]) Toast.makeText(context, "Данните са запазени!", Toast.LENGTH_SHORT).show();
        });

        // 3. Смяна на методи за плащане
        rgPayment.setOnCheckedChangeListener((group, checkedId) -> {
            layoutCard.setVisibility(checkedId == R.id.rbCard ? View.VISIBLE : View.GONE);
        });

        // БУТОН ЗА ПОТВЪРЖДЕНИЕ
        formView.findViewById(R.id.btnFinalConfirm).setOnClickListener(v -> {
            String firstName = etFirst.getText().toString().trim();
            String lastName = etLast.getText().toString().trim();

            if (firstName.isEmpty() || lastName.isEmpty()) {
                Toast.makeText(context, "Моля, въведете име и фамилия", Toast.LENGTH_SHORT).show();
                return;
            }

            String fullName = firstName + " " + lastName;
            formDialog.dismiss();
            showSuccessDialog(context, car, fullName);
        });

        formDialog.show();
    }

    private void showSuccessDialog(Context context, Car car, String name) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View successView = LayoutInflater.from(context).inflate(R.layout.dialog_booking_success, null);
        builder.setView(successView);
        AlertDialog dialog = builder.create();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        // Текстови полета в успешния прозорец
        TextView tvName = successView.findViewById(R.id.tvPassengerName);
        TextView tvDetails = successView.findViewById(R.id.tvSuccessDetails);

        // Попълване на данните (Име + Марка кола)
        tvName.setText("Пътник: " + name);
        tvDetails.setText("Успешно наехте: " + car.getTitle() + "\nДата: 05.06.2026");

        successView.findViewById(R.id.btnSuccessClose).setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    @Override
    public int getItemCount() { return carList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvPrice;
        ImageView ivCar;
        Button btnBookNow;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvCarTitle);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            ivCar = itemView.findViewById(R.id.ivCar);
            btnBookNow = itemView.findViewById(R.id.btnBookNow);
        }
    }
}