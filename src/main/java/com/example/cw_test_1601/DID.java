package com.example.cw_test_1601;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;


import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;


public class DID extends Storage implements Initializable {

    @FXML
    public Label errorNotFound;
    @FXML
    public TextField deleteItem;
    @FXML
    public TableView<Available> tableCodes;
    @FXML
    public TableColumn<Available,String> codes;
    @FXML
    public TableColumn<Available,String> names;

    List<List<Object>> mainList=getItemDetailsList();
    ObservableList<Available> codeList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        codes.setCellValueFactory(new PropertyValueFactory<>("code"));
        names.setCellValueFactory(new PropertyValueFactory<>("name"));
        try {
            getList();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        tableCodes.setItems(codeList);
    }

    public void deleteBtnClick() throws FileNotFoundException {
        mainList =getItemDetailsList();
        String itemCodeDlt= deleteItem.getText();
        boolean found=false;
        for(List<Object> item: mainList){
            if(item.get(0).equals(itemCodeDlt)){
                found=true;
                mainList.remove(item);
                codeList.clear();
                getList();
                tableCodes.setItems(codeList);
                break;
            }
        }
        if(found){
            errorNotFound.setText("The item with code "+itemCodeDlt+" has been deleted");
        }
        else{
            errorNotFound.setText("Code not found. Please enter a valid code");
        }
    }
    public void getList() throws FileNotFoundException {
        for (List<Object> lists :sortedList() ) {
            codeList.add(new Available(lists.get(0).toString(), lists.get(1).toString()));
        }

        // Set the selected code to textField
        tableCodes.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Available selectedCode = tableCodes.getSelectionModel().getSelectedItem();
                if (selectedCode != null) {
                    deleteItem.setText(selectedCode.getCode());
                }
            }
        });

    }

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

    public  void selectionSort( String[] array ) {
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
}










