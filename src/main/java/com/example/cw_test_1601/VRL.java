package com.example.cw_test_1601;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class VRL extends Controller implements Initializable {

    @FXML
    public TableView<Dealer> dealerTable =new TableView<>();

    @FXML
    public TableColumn<Dealer, String> name;

    @FXML
    public TableColumn<Dealer, String> teleNo;

    @FXML
    public TableColumn<Dealer, String> locations;

    List<List<Object>> details=new ArrayList<>(List.of());
    List<List<Object>> sortedDetails=new ArrayList<>(List.of());
    ObservableList<Dealer> dealersList = FXCollections.observableArrayList();


    public VRL(){

    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        name.setCellValueFactory(new PropertyValueFactory<>("Name"));
        teleNo.setCellValueFactory(new PropertyValueFactory<>("TelephoneNumber"));
        locations.setCellValueFactory(new PropertyValueFactory<>("Location"));
        dealerTable.setItems(dealersList);
        try {
            getList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void sortLocation() throws IOException {
        getDetails();
        String[] locations=new String[details.size()];
        for(int i=0;i< details.size();i++){
            locations[i] = details.get(i).get(2).toString().trim();
        }
        selectionSort(locations);
        for(String location:locations){
            for(List<Object> objects:details){
                if(objects.get(2).toString().trim().equals(location)){
                    sortedDetails.add(objects);
                }
            }
        }
    }
    // Add items to the table
    public void getList() throws IOException {
        sortLocation();
        for(List<Object> objects:sortedDetails){
            String name=objects.get(0).toString().trim();
            String number=objects.get(1).toString().trim();
            String location=objects.get(2).toString().trim();
            dealersList.add(new Dealer(name,number,location));
        }
    }
    // Make the table empty to set new elements
    public void getDetails() throws IOException {
        dealersList.clear();
        details.clear();
        sortedDetails.clear();
        for (String list : selectedDealers) {
            File file=new File(list.trim() + ".txt");
            file.setReadOnly();
            BufferedReader reader = new BufferedReader(new FileReader(list.trim() + ".txt"));
            String line = reader.readLine();
            String[] splitted=line.split(",");
            details.add(List.of(splitted));
        }
    }

    // Implementation of the user sort
    public static void selectionSort( String[] array ) {
        for ( int i=0; i < array.length-1; i++ ) {
            int min = i;
            for ( int j=i+1; j < array.length; j++ )
                if ( array[j].compareTo( array[min] ) < 0 )
                    min = j;
            String temp = array[i];
            array[i] = array[min];
            array[min] = temp;
        }
    }
}

