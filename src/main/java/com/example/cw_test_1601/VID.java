package com.example.cw_test_1601;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import java.io.FileNotFoundException;
import java.net.URL;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;


public class VID extends Storage implements Initializable {

    public List<List<Object>> mainList =getItemDetailsList();
    @FXML
    public TableView<Items> viewTable =new TableView<>();

    @FXML
    public TableColumn<Items, String> brand;

    @FXML
    public TableColumn<Items, String> category;

    @FXML
    public TableColumn<Items, String> code;

    @FXML
    public TableColumn<Items, LocalDate> date;

    @FXML
    public TableColumn<Items, String> name;

    @FXML
    public TableColumn<Items, Double> price;

    @FXML
    public TableColumn<Items, Integer> quantity;

    @FXML
    public TableColumn<Items,Double> totalCost;
    @FXML
    public Text fullTotal;

    ObservableList<Items> list = FXCollections.observableArrayList();

    public VID() {
    }

    // Setting platform to the item table
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        code.setCellValueFactory(new PropertyValueFactory<>("Code"));
        name.setCellValueFactory(new PropertyValueFactory<>("Name"));
        brand.setCellValueFactory(new PropertyValueFactory<>("Brand"));
        price.setCellValueFactory(new PropertyValueFactory<>("Price"));
        quantity.setCellValueFactory(new PropertyValueFactory<>("Quantity"));
        category.setCellValueFactory(new PropertyValueFactory<>("Category"));
        date.setCellValueFactory(new PropertyValueFactory<>("Date"));
        totalCost.setCellValueFactory(new PropertyValueFactory<>("totalCost"));

        code.setReorderable(false);
        name.setReorderable(false);
        brand.setReorderable(false);
        price.setReorderable(false);
        quantity.setReorderable(false);
        category.setReorderable(false);
        date.setReorderable(false);
        totalCost.setReorderable(false);

        viewTable.setItems(list);
        try {
            getList();
            fullTotal();
        } catch (FileNotFoundException ignored) {
        }
    }

    // Adding the item details to the table
    public void getList() throws FileNotFoundException {
        for (List<Object> lists :sortedList() ) {
            list.add(new Items(lists.get(0).toString(), lists.get(1).toString(), lists.get(2).toString(), Double.parseDouble((String) lists.get(3)),
                    lists.get(4).toString(), lists.get(5).toString(), LocalDate.parse(lists.get(6).toString()),Double.parseDouble(lists.get(8).toString())));
        }

    }

    // Get the new lis of data with sorted code values
    public List<List<Object>> sortedList(){
        List<List<Object>> newSortedList = new ArrayList<>(List.of());
        String[] sortingCode=new String[mainList.size()];
        for(int i = 0; i< mainList.size(); i++) {
            sortingCode[i]= mainList.get(i).get(0).toString();
        }

        // Using the sorting method
        selectionSort(sortingCode);
        for (String code : sortingCode) {
            for(List<Object> lists: mainList){
                if(lists.get(0).toString().equals(code)){
                    newSortedList.add(lists);
                }
            }
        }
       return newSortedList;
    }
    // Implementation of the user sort
    public static void selectionSort( String[] array ) {
        for ( int i=0; i < array.length-1; i++ )
        {
            int min = i;
            for ( int j=i+1; j < array.length; j++ )
                if ( array[j].compareTo( array[min] ) < 0 )
                    min = j;

            String temp = array[i];
            array[i] = array[min];
            array[min] = temp;
        }

    }
    void fullTotal(){
        DecimalFormat decimalFormat = new DecimalFormat("#,###.##");
        decimalFormat.setGroupingUsed(true);
        decimalFormat.setGroupingSize(3);
        double total = 0;
        for (List<Object> objects : mainList) {
            total += Double.parseDouble(objects.get(objects.size() - 1).toString());
        }
        decimalFormat.format(total);
        String formatTotal=String.format("Rs. %,.2f",total);
        fullTotal.setText(formatTotal);
    }
}
