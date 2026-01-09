package com.example.cw_test_1601;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class SDD {

    SDD() throws IOException {
        select();
    }

    // Randomly Selecting dealers
    public static ArrayList<String> select() throws IOException {
        Random random = new Random();
        File file =new File("Dealer Names.txt");
        file.setReadOnly();
        BufferedReader reader = new BufferedReader(new FileReader("Dealer Names.txt"));
        String line;
        ArrayList<String> dealers = new ArrayList<>();
        while ((line = reader.readLine()) != null) {
            dealers.add(line);
        }
        ArrayList<String> selectedDealers =new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            int selectedName = random.nextInt(dealers.size());
            selectedDealers.add(dealers.get(selectedName));
            dealers.remove(selectedName); // To avoid duplicate
        }
        return selectedDealers;
    }

}
