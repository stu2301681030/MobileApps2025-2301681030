package com.example.travelapp.Activities;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.Adapters.HousingAdapter;
import com.example.travelapp.Domains.PopularDomain;
import com.example.travelapp.R;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;

public class HousingActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private HousingAdapter adapter;
    private ArrayList<PopularDomain> fullList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_housing);

        initData();
        initView();
    }

    private void initData() {
        fullList = new ArrayList<>();
        // Данните ти с подробно описание и категория накрая
        fullList.add(new PopularDomain("Grand Hotel Sofia", "София, Център", "Елегантно реновираната сграда представлява луксозен хотел със стълбище от жълт пясък, водещо до 3 елегантни и очарователни етажа с очарователно декорирани стаи. Те разполагат с плоскоекранен телевизор с кабелни програми, безплатен Wi-Fi достъп и минибар, който се ползва срещу допълнително заплащане. Просторните и светли бани са с ободряващи душове.", 70, true, 8.9, "hotel_sofia", "h1", true, 550, "Хотели"));
        fullList.add(new PopularDomain("Къща 'Родопски рай'", "с. Гела", "Вилата е на 3 нива, като първото ниво е със самостоятелен вход, с 4 легла, камина, телевизор, баня с тоалетна и две двойни спални. Второто ниво разполага с ъглов диван, камина, оборудвана кухня, механа, телевизор, баня с тоалетна и тераса. Третото ниво има две двойни спални, като в допълнение и в двете стаи има по едно единично легло. На етажа има също баня с тоалетна, обслужваща двете спални.", 5, true, 4.8, "house", "h2", true, 120, "Къщи"));
        fullList.add(new PopularDomain("Sea View Resort", "Сл. Бряг", "Всяка стая разполага със собствена напълно оборудвана кухня с фурна, хладилник, кафемашина, микровълнова печка, двойна мивка, порцеланови кухненски прибори и хол, в който могат да се настанят допълнителни 4 души.", 8, true, 4.5, "sea_resort", "h3", true, 180, "Хотели"));
        fullList.add(new PopularDomain("Вила 'Езерото'", "Панчарево", "В комплекса функционира SPA център с лековита минерална вода. Програмите ни за лечение са под постоянното пряко наблюдение на компетентен лекар. Уникалното при нас е, че в целия комплекс топлата вода, която се използва е минерална, включително и в стаите.", 6, false, 7.7, "vila_ezeroto", "h4", false, 300, "Къщи"));
        fullList.add(new PopularDomain("Hilton Garden", "Варна", "В нашите просторни стаи ни очаква постоянен комфорт, където в основата са добрата нощна почивка и продуктивната сутрин. С уютни легла, щедри работни пространства и обмислени докосвания ще завършвате всеки ден с блажена въздишка.", 10, true, 7.6, "varna", "h5", true, 510, "Хотели"));
    }

    private void initView() {
        recyclerView = findViewById(R.id.recyclerHousing);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            adapter = new HousingAdapter(fullList);
            recyclerView.setAdapter(adapter);
        }

        ImageView backBtn = findViewById(R.id.backBtnHousing);
        if (backBtn != null) {
            backBtn.setOnClickListener(v -> finish());
        }

        ChipGroup chipGroup = findViewById(R.id.housingChipGroup);
        if (chipGroup != null) {
            chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
                if (checkedIds.contains(R.id.chipHotels)) {
                    // ПРОМЯНА: Филтрираме по името на категорията
                    filterList("Хотели");
                } else if (checkedIds.contains(R.id.chipHouses)) {
                    // ПРОМЯНА: Филтрираме по името на категорията
                    filterList("Къщи");
                } else {
                    if (adapter != null) adapter.updateList(fullList);
                }
            });
        }
    }

    private void filterList(String categoryName) {
        ArrayList<PopularDomain> filtered = new ArrayList<>();
        for (PopularDomain item : fullList) {
            // ВАЖНО: Сравняваме с категорията (getCategory()), а не с текста в описанието
            if (item.getCategory() != null && item.getCategory().equalsIgnoreCase(categoryName)) {
                filtered.add(item);
            }
        }
        if (adapter != null) {
            adapter.updateList(filtered);
        }
    }
}