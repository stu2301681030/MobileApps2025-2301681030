package com.example.travelapp.Activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.example.travelapp.R;
import com.github.jinatonic.confetti.CommonConfetti;
import com.github.jinatonic.confetti.ConfettiManager;
import com.github.jinatonic.confetti.ConfettoGenerator;
import com.github.jinatonic.confetti.confetto.BitmapConfetto;
import java.util.Arrays;
import java.util.List;

public class GiftCardsActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private LinearLayoutManager layoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gift_cards);

        // --- ДОБАВЕНА ЧАСТ ЗА СТРЕЛКА НАЗАД ---
        ImageView btnBackTop = findViewById(R.id.btnBackTop);
        if (btnBackTop != null) {
            btnBackTop.setOnClickListener(v -> finish());
        }
        // --------------------------------------

        recyclerView = findViewById(R.id.giftRecyclerView);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(layoutManager);

        // Магнитно центриране на картите при плъзгане
        new PagerSnapHelper().attachToRecyclerView(recyclerView);

        setupGiftAdapter();

        // Бутони за навигация (стрелките от твоя дизайн)
        View btnRight = findViewById(R.id.btnRight);
        View btnLeft = findViewById(R.id.btnLeft);

        if (btnRight != null) btnRight.setOnClickListener(v -> moveScroll(1));
        if (btnLeft != null) btnLeft.setOnClickListener(v -> moveScroll(-1));
    }

    private void moveScroll(int direction) {
        int pos = layoutManager.findFirstCompletelyVisibleItemPosition();
        if (pos == -1) pos = layoutManager.findFirstVisibleItemPosition();
        if (pos != RecyclerView.NO_POSITION) {
            recyclerView.smoothScrollToPosition(pos + direction);
        }
    }

        private void setupGiftAdapter() {
            List<String> rewards = Arrays.asList("Ваучер за 100 лв.", "EMPTY", "Ваучер за 500 лв.", "EMPTY");
            List<String> codes = Arrays.asList("GIFT100", "NONE", "GIFT500", "NONE");
            recyclerView.setAdapter(new GiftAdapter(rewards, codes));
        }

        private class GiftAdapter extends RecyclerView.Adapter<GiftAdapter.ViewHolder> {
            List<String> rewards, codes;
            GiftAdapter(List<String> r, List<String> c) { this.rewards = r; this.codes = c; }

            @NonNull @Override public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int t) {
                return new ViewHolder(LayoutInflater.from(p.getContext()).inflate(R.layout.item_gift_card, p, false));
            }

            @Override public void onBindViewHolder(@NonNull ViewHolder h, int p) {
                String reward = rewards.get(p);
                String code = codes.get(p);
                boolean isWin = !reward.equals("EMPTY");

                if (isWin) {
                    h.titleText.setText("ЧЕСТИТО! ✨");
                    h.titleText.setTextColor(Color.parseColor("#FFD700"));
                    h.rewardText.setText(reward);
                    h.codeText.setText("КОД: " + code);
                    h.codeText.setVisibility(View.VISIBLE);
                    h.btnShare.setVisibility(View.VISIBLE); // Показваме иконата при печалба
                } else {
                    h.titleText.setText("УПС... ☹️");
                    h.titleText.setTextColor(Color.parseColor("#FF5252"));
                    h.rewardText.setText("Опитай пак следващия път!");
                    h.codeText.setVisibility(View.GONE);
                    h.btnShare.setVisibility(View.GONE); // Скриваме иконата при загуба
                }

                // ЛОГИКА ЗА СПОДЕЛЯНЕ
                h.btnShare.setOnClickListener(v -> {
                    String shareText = "Виж какво спечелих от TravelApp: " + reward + "! Моят промо код е: " + code;
                    Intent sendIntent = new Intent();
                    sendIntent.setAction(Intent.ACTION_SEND);
                    sendIntent.putExtra(Intent.EXTRA_TEXT, shareText);
                    sendIntent.setType("text/plain");

                    Intent shareIntent = Intent.createChooser(sendIntent, "Сподели чрез:");
                    v.getContext().startActivity(shareIntent);
                });

                h.itemView.setOnClickListener(v -> {
                    if (h.isFront) {
                        flipCard(h.frontSide, h.backSide, isWin);
                        h.isFront = false;
                    }
                });
            }

            private void flipCard(View front, View back, boolean isWin) {
                front.animate().rotationY(90).setDuration(300).withEndAction(() -> {
                    front.setVisibility(View.GONE);
                    back.setVisibility(View.VISIBLE);
                    back.setAlpha(1f);
                    back.setRotationY(-90);
                    back.animate().rotationY(0).setDuration(300).withEndAction(() -> {
                        final ViewGroup rootView = (ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content);
                        if (isWin) {
                            int[] colors = {Color.YELLOW, Color.CYAN, Color.MAGENTA, Color.GREEN, Color.RED, Color.WHITE};
                            CommonConfetti.explosion(rootView, rootView.getWidth() / 2, rootView.getHeight() / 2, colors).oneShot();
                            CommonConfetti.rainingConfetti(rootView, colors).stream(2000);
                        } else {
                            rainSadEmojis(rootView);
                        }
                    }).start();
                }).start();
            }

            private void rainSadEmojis(ViewGroup root) {
                final Bitmap sad = createEmojiBitmap("☹️");
                ConfettoGenerator gen = random -> new BitmapConfetto(sad);
                new ConfettiManager(root.getContext(), gen, new com.github.jinatonic.confetti.ConfettiSource(0, -50, root.getWidth(), -50), root)
                        .setEmissionDuration(2000).setEmissionRate(10).setVelocityY(200, 400).animate();
            }

            private Bitmap createEmojiBitmap(String emoji) {
                Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
                paint.setTextSize(80);
                float baseline = -paint.ascent();
                Bitmap image = Bitmap.createBitmap((int)paint.measureText(emoji), (int)(baseline + paint.descent()), Bitmap.Config.ARGB_8888);
                new Canvas(image).drawText(emoji, 0, baseline, paint);
                return image;
            }

            @Override public int getItemCount() { return rewards.size(); }

            class ViewHolder extends RecyclerView.ViewHolder {
                View frontSide, backSide;
                TextView rewardText, codeText, titleText;
                ImageView btnShare; // Иконата за споделяне
                boolean isFront = true;

                ViewHolder(View v) {
                    super(v);
                    frontSide = v.findViewById(R.id.cardFront);
                    backSide = v.findViewById(R.id.cardBack);
                    rewardText = v.findViewById(R.id.tvRewardText);
                    codeText = v.findViewById(R.id.promoCodeBack);
                    titleText = v.findViewById(R.id.tvTitle);
                    btnShare = v.findViewById(R.id.btnShare); // Свързваме с XML
                }
            }
        }
    }