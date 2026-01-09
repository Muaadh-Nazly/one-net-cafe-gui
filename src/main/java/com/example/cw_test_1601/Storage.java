package com.example.cw_test_1601;

import java.util.List;

public abstract class Storage {
    // To store and pass the item list to different classes
    public static List<List<Object>> getItemDetailsList() {
        return AID.getAidList();
    }
    public static List<Object> getUpdList(){
        return UID.getUpdList();
    }
}
