package com.example.travelapp.Domains;

public class FlightDomain {
    private String airline;
    private String depTime;
    private String arrTime;
    private double price;
    private String logo; // име на картинката в drawable

    public FlightDomain(String airline, String depTime, String arrTime, double price, String logo) {
        this.airline = airline;
        this.depTime = depTime;
        this.arrTime = arrTime;
        this.price = price;
        this.logo = logo;
    }

    // Getters
    public String getAirline() { return airline; }
    public String getDepTime() { return depTime; }
    public String getArrTime() { return arrTime; }
    public double getPrice() { return price; }
    public String getLogo() { return logo; }
}