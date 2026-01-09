package com.example.cw_test_1601;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class UID extends Storage implements Initializable {

    public TextField updCode;
    public Button updCodeBtn;
    public Label errorNotFound;
    public List<List<Object>> mainList =getItemDetailsList();
    public static List<Object> updList=new ArrayList<>(List.of());

    @FXML
    public TableView<Available> tableCodes;
    @FXML
    public TableColumn<Available,String> codes;
    @FXML
    public TableColumn<Available,String> names;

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

    // Method to clarify the presence of item
    public List<Object> onClickGetDts(ActionEvent e) throws IOException {
        String itemCodeUpd = updCode.getText();
        boolean found = false;
        for (List<Object> item : mainList) {
            if (item.get(0).equals(itemCodeUpd)) {
                found = true;
                updList=item;
                errorNotFound.setText("");
                break;
            }
        }
        if (found) {
            Stage prevStage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            prevStage.close();
            Stage uidStage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("UID 2.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 500, 800);
            uidStage.setTitle("Update Item Details");
            uidStage.setScene(scene);
            uidStage.setResizable(false);
            uidStage.show();

            uidStage.setOnCloseRequest(event -> {
                event.consume();
                uidStage.close();
                prevStage.show();

            });
        }
        else {
            errorNotFound.setText("Code not found. Please enter a valid code");
        }

        return updList;
    }

    // Return upd list
    public static List<Object> getUpdList() {
        return updList;
    }

    public void getList() throws FileNotFoundException {
        for (List<Object> lists :sortedList() ) {
           codeList.add(new Available(lists.get(0).toString(), lists.get(1).toString()));
        }

        //Set the selected code to the textField
        tableCodes.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Available selectedCode = tableCodes.getSelectionModel().getSelectedItem();
                if (selectedCode != null) {
                    updCode.setText(selectedCode.getCode());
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
