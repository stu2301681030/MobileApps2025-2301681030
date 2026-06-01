package com.example.travelapp.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.Activities.BookingActivity;
import com.example.travelapp.Domains.FlightDomain;
import com.example.travelapp.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;

public class FlightAdapter extends RecyclerView.Adapter<FlightAdapter.ViewHolder> {
    private ArrayList<FlightDomain> items;

    public FlightAdapter(ArrayList<FlightDomain> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_flight, parent, false);
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FlightDomain item = items.get(position);

        holder.txtDep.setText(item.getDepTime());
        holder.txtArr.setText(item.getArrTime());
        holder.txtPrice.setText("$" + (int) item.getPrice());

        // Динамично зареждане на логото от drawable
        Context context = holder.itemView.getContext();
        int drawableResourceId = context.getResources().getIdentifier(item.getLogo(), "drawable", context.getPackageName());
        if (drawableResourceId != 0) {
            holder.imgLogo.setImageResource(drawableResourceId);
        } else {
            // Слагаме икона по подразбиране, ако логото липсва
            holder.imgLogo.setImageResource(android.R.drawable.ic_menu_send);
        }

        // Клик върху бутона Select за отваряне на детайлите
        holder.btnSelect.setOnClickListener(v -> {
            showDetailDialog(v.getContext(), item);
        });
    }

    private void showDetailDialog(Context context, FlightDomain flight) {
        // Създаваме модерния BottomSheet прозорец
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_flight_details, null);

        // Свързваме елементите от XML-а на диалога
        TextView airline = view.findViewById(R.id.txtDetailAirline);
        TextView price = view.findViewById(R.id.txtDetailPrice);
        ImageView logo = view.findViewById(R.id.imgDetailLogo);
        Button btnConfirmAndPay = view.findViewById(R.id.btnConfirmBooking);

        airline.setText(flight.getAirline());
        price.setText("$" + (int) flight.getPrice());

        int drawableResourceId = context.getResources().getIdentifier(flight.getLogo(), "drawable", context.getPackageName());
        if (drawableResourceId != 0) {
            logo.setImageResource(drawableResourceId);
        }

        // При натискане на "Confirm & Pay" отиваме към BookingActivity
        btnConfirmAndPay.setOnClickListener(v -> {
            bottomSheetDialog.dismiss(); // Затваряме малкия прозорец
            Intent intent = new Intent(context, BookingActivity.class);
            context.startActivity(intent);
        });

        bottomSheetDialog.setContentView(view);
        bottomSheetDialog.show();
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDep, txtArr, txtPrice;
        ImageView imgLogo;
        Button btnSelect;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDep = itemView.findViewById(R.id.txtDepartureTime);
            txtArr = itemView.findViewById(R.id.txtArrivalTime);
            txtPrice = itemView.findViewById(R.id.txtFlightPrice);
            imgLogo = itemView.findViewById(R.id.imgAirlineLogo);
            btnSelect = itemView.findViewById(R.id.btnSelectFlight);
        }
    }
}