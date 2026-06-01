package com.example.travelapp.Models;

public class Car {
    private String title, type, rating, reviewsCount, companyName;
    private double pricePerDay;
    private int seats, bags, doors, imageResId, logoResId;
    private boolean freeCancel;

    public Car(String title, String type, double pricePerDay, int seats, int bags, int doors,
               int imageResId, String rating, String reviewsCount, String companyName,
               int logoResId, boolean freeCancel) {
        this.title = title;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.seats = seats;
        this.bags = bags;
        this.doors = doors;
        this.imageResId = imageResId;
        this.rating = rating;
        this.reviewsCount = reviewsCount;
        this.companyName = companyName;
        this.logoResId = logoResId;
        this.freeCancel = freeCancel;
    }

    // Getters
    public String getTitle() { return title; }
    public String getType() { return type; }
    public double getPricePerDay() { return pricePerDay; }
    public int getSeats() { return seats; }
    public int getBags() { return bags; }
    public int getDoors() { return doors; }
    public int getImageResId() { return imageResId; }
    public String getRating() { return rating; }
    public String getReviewsCount() { return reviewsCount; }
    public String getCompanyName() { return companyName; }
    public int getLogoResId() { return logoResId; }
    public boolean isFreeCancel() { return freeCancel; }
}