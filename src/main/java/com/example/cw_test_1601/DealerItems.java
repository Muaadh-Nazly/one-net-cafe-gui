package com.example.cw_test_1601;

public class DealerItems {
    private final String itemName;
    private final String itemBrand;
    private final Double itemPrice;

    private final Integer itemQuantity;

    public DealerItems(String name, String brand, Double price, Integer quantity) {
        this.itemName = name;
        this.itemBrand=brand;
        this.itemPrice = price;
        this.itemQuantity = quantity;
    }

    public String getItemName() {
        return itemName;
    }

    public String getItemBrand() {
        return itemBrand;
    }

    public Double getItemPrice() {
        return itemPrice;
    }

    public Integer getItemQuantity() {
        return itemQuantity;
    }
}

