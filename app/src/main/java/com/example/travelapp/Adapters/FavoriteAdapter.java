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
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;
import java.util.ArrayList;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.ViewHolder> {
    ArrayList<PopularDomain> items;

    public FavoriteAdapter(ArrayList<PopularDomain> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_favorite, parent, false);
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PopularDomain item = items.get(position);

        // Попълване на данните
        holder.titleTxt.setText(item.getTitle());
        holder.locationTxt.setText(item.getLocation());
        holder.scoreTxt.setText(String.valueOf(item.getScore()));
        holder.priceTxt.setText("$" + item.getPrice() + "/night");

        // Зареждане на снимката с Glide и заоблени ъгли
        int drawableResId = holder.itemView.getResources().getIdentifier(item.getPic(),
                "drawable", holder.itemView.getContext().getPackageName());

        Glide.with(holder.itemView.getContext())
                .load(drawableResId)
                .transform(new CenterCrop(), new GranularRoundedCorners(40, 40, 40, 40))
                .into(holder.pic);

        // 1. Клик върху цялата карта - отваря детайли
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), DetailActivity.class);
            intent.putExtra("object", item);
            holder.itemView.getContext().startActivity(intent);
        });

        // 2. Бутон за споделяне (Креативната опция)
        holder.shareBtn.setOnClickListener(v -> {
            String shareMessage = "Виж това страхотно място: " + item.getTitle() +
                    "\nЛокация: " + item.getLocation() +
                    "\nИзпратено от моето Travel App!";

            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            sendIntent.setType("text/plain");

            Intent shareIntent = Intent.createChooser(sendIntent, "Сподели чрез:");
            holder.itemView.getContext().startActivity(shareIntent);
        });

        // 3. Бутон за премахване от любими
        holder.removeBtn.setOnClickListener(v -> {
            items.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, items.size());
            Toast.makeText(holder.itemView.getContext(), "Премахнато от любими", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTxt, locationTxt, priceTxt, scoreTxt;
        ImageView pic, removeBtn, shareBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTxt = itemView.findViewById(R.id.titleFav);
            locationTxt = itemView.findViewById(R.id.locationFav);
            priceTxt = itemView.findViewById(R.id.priceFav);
            scoreTxt = itemView.findViewById(R.id.scoreFav);
            pic = itemView.findViewById(R.id.picFav);
            removeBtn = itemView.findViewById(R.id.removeBtn);
            shareBtn = itemView.findViewById(R.id.shareBtn);
        }
    }
}