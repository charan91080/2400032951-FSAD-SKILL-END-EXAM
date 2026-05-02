package com.klef.fsad.exam;

import jakarta.persistence.*;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String customerName;
    private String roomType;
    private double price;

    // Default Constructor
    public Booking() {}

    // Parameterized Constructor
    public Booking(String customerName, String roomType, double price) {
        this.customerName = customerName;
        this.roomType = roomType;
        this.price = price;
    }

    // Getters & Setters
    public int getId() { return id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        this.price = price;
    }
}