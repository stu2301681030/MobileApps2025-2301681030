package com.example.travelapp.Domains;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "favorites_table")
public class PopularDomain implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id; // Уникално ID за базата данни

    private String title;
    private String location;
    private String description;
    private int bed;
    private boolean guide;
    private double score;
    private String pic;
    private String detailPic;
    private boolean wifi;
    private int price;
    private String category;

    // Празен конструктор (Задължителен за Room)
    public PopularDomain() {
    }

    // Основен конструктор - добавяме @Ignore, за да не се бърка Room
    @Ignore
    public PopularDomain(String title, String location, String description, int bed, boolean guide, double score, String pic, String detailPic, boolean wifi, int price, String category) {
        this.title = title;
        this.location = location;
        this.description = description;
        this.bed = bed;
        this.guide = guide;
        this.score = score;
        this.pic = pic;
        this.detailPic = detailPic;
        this.wifi = wifi;
        this.price = price;
        this.category = category;
    }

    // --- GETTERS И SETTERS ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getBed() { return bed; }
    public void setBed(int bed) { this.bed = bed; }

    public boolean isGuide() { return guide; }
    public void setGuide(boolean guide) { this.guide = guide; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public String getPic() { return pic; }
    public void setPic(String pic) { this.pic = pic; }

    public String getDetailPic() { return detailPic; }
    public void setDetailPic(String detailPic) { this.detailPic = detailPic; }

    public boolean isWifi() { return wifi; }
    public void setWifi(boolean wifi) { this.wifi = wifi; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}