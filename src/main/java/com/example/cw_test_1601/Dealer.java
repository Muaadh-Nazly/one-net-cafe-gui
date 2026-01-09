package com.example.cw_test_1601;

public class Dealer {
    private final String name;
    private final String telephoneNumber;
    private final String location;

    public Dealer(String name, String telephoneNumber, String location) {
        this.name = name;
        this.telephoneNumber = telephoneNumber;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public String getLocation() {
        return location;
    }
}

