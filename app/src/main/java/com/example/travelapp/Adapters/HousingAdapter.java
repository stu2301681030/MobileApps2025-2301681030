package com.example.travelapp.Adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.travelapp.Activities.DetailActivity;
import com.example.travelapp.Activities.MapsWebActivity;
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;
import java.util.ArrayList;

public class HousingAdapter extends RecyclerView.Adapter<HousingAdapter.ViewHolder> {
    ArrayList<PopularDomain> items;

    public HousingAdapter(ArrayList<PopularDomain> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // ТУК Е КЛЮЧЪТ: Използваме твоя нов дизайн
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_housing, parent, false);
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PopularDomain item = items.get(position);

        holder.titleTxt.setText(item.getTitle());
        holder.addressTxt.setText(item.getLocation());
        holder.priceTxt.setText("$" + item.getPrice() + "/за нощ");

        // Зареждане на снимката
        int drawableResId = holder.itemView.getResources().getIdentifier(item.getPic(),
                "drawable", holder.itemView.getContext().getPackageName());

        Glide.with(holder.itemView.getContext())
                .load(drawableResId)
                .into(holder.pic);

        // Отваряне на детайли при клик върху снимката
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), DetailActivity.class);
            intent.putExtra("object", item);
            holder.itemView.getContext().startActivity(intent);
        });

        // Бутон за Карта
        holder.btnMap.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), MapsWebActivity.class);
            intent.putExtra("location", item.getTitle() + " " + item.getLocation());
            holder.itemView.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // Метод за обновяване на списъка при филтриране
    public void updateList(ArrayList<PopularDomain> newList) {
        this.items = newList;
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTxt, addressTxt, priceTxt;
        ImageView pic, btnFav, btnMap;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTxt = itemView.findViewById(R.id.titleHousingTxt);
            addressTxt = itemView.findViewById(R.id.addressTxt);
            priceTxt = itemView.findViewById(R.id.priceHousingTxt);
            pic = itemView.findViewById(R.id.picHousing);
            btnFav = itemView.findViewById(R.id.btnFavHousing);
            btnMap = itemView.findViewById(R.id.btnMapHousing);
        }
    }
}