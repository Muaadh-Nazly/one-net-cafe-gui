package com.example.cw_test_1601;

import java.time.LocalDate;

public class Items {
    private final String code;
    private final String name;
    private final String brand;
    private final Double price;
    private final Integer quantity;
    private final String category;
    private final LocalDate date;

    private final Double totalCost;
    public Items(String code, String name, String brand, Double price, String quantity, String category, LocalDate date, Double totalCost) {
        this.code = code;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.quantity = Integer.valueOf(quantity);
        this.category = category;
        this.date = date;
        this.totalCost=totalCost;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public Double getTotalCost(){ return totalCost;}
}
