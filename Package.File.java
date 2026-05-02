package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "hotel_table")
public class Hotel {

    @Id
    private Integer hotelId;   // manually provided

    private String name;
    private String date;
    private String status;
    private String location;
    private double price;

    // Constructors
    public Hotel() {}

    public Hotel(Integer hotelId, String name, String date, String status, String location, double price) {
        this.hotelId = hotelId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.price = price;
    }

    // Getters & Setters
    public Integer getHotelId() { return hotelId; }
    public void setHotelId(Integer hotelId) { this.hotelId = hotelId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}