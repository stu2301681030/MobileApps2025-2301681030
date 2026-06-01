package com.example.travelapp.Adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners;
import com.example.travelapp.Activities.DetailActivity;
import com.example.travelapp.Activities.MapsWebActivity; // Импортираме новия екран
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;

import java.util.ArrayList;

public class PopularAdapter extends RecyclerView.Adapter<PopularAdapter.ViewHolder> {
    ArrayList<PopularDomain> items;
    private boolean isHousingLayout = false;

    public PopularAdapter(ArrayList<PopularDomain> items) {
        this.items = items;
        this.isHousingLayout = false;
    }

    public PopularAdapter(ArrayList<PopularDomain> items, boolean isHousingLayout) {
        this.items = items;
        this.isHousingLayout = isHousingLayout;
    }

    public void updateList(ArrayList<PopularDomain> newList) {
        this.items = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PopularAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isHousingLayout ? R.layout.viewholder_housing : R.layout.viewholder_popular;
        View inflate = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull PopularAdapter.ViewHolder holder, int position) {
        PopularDomain item = items.get(position);

        holder.titleTxt.setText(item.getTitle());
        holder.locationTxt.setText(item.getLocation());

        if (holder.scoreTxt != null) {
            holder.scoreTxt.setText(String.valueOf(item.getScore()));
        }

        if (holder.priceTxt != null) {
            holder.priceTxt.setText("$" + item.getPrice() + "/night");
        }

        int drawableResId = holder.itemView.getResources().getIdentifier(item.getPic(),
                "drawable", holder.itemView.getContext().getPackageName());

        Glide.with(holder.itemView.getContext())
                .load(drawableResId)
                .transform(new CenterCrop(), new GranularRoundedCorners(40, 40, 40, 40))
                .into(holder.pic);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), DetailActivity.class);
            intent.putExtra("object", item);
            holder.itemView.getContext().startActivity(intent);
        });

        if (holder.btnFav != null) {
            holder.btnFav.setOnClickListener(v -> {
                Toast.makeText(holder.itemView.getContext(), item.getTitle() + " добавен в любими!", Toast.LENGTH_SHORT).show();
                holder.btnFav.setImageResource(R.drawable.heart_icon);
            });
        }

        // КОРИГИРАН БУТОН ЗА КАРТА - отваря MapsWebActivity
        if (holder.btnMap != null) {
            holder.btnMap.setOnClickListener(v -> {
                Intent intent = new Intent(holder.itemView.getContext(), MapsWebActivity.class);
                intent.putExtra("location", item.getLocation());
                holder.itemView.getContext().startActivity(intent);
            });
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTxt, locationTxt, scoreTxt, priceTxt;
        ImageView pic, btnFav, btnMap;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            titleTxt = itemView.findViewById(isHousingLayout ? R.id.titleHousingTxt : R.id.titleTxt);
            locationTxt = itemView.findViewById(isHousingLayout ? R.id.addressTxt : R.id.locationTxt);
            scoreTxt = itemView.findViewById(isHousingLayout ? R.id.scoreTxt : R.id.scoreTxt);
            pic = itemView.findViewById(isHousingLayout ? R.id.picHousing : R.id.picImg);

            priceTxt = itemView.findViewById(R.id.priceHousingTxt);
            btnFav = itemView.findViewById(R.id.btnFavHousing);
            btnMap = itemView.findViewById(R.id.btnMapHousing);
        }
    }
}